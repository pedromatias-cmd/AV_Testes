package com.example.demo.auth.service;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.auth.domain.Usuario;
import com.example.demo.auth.exception.CamposObrigatoriosVaziosException;
import com.example.demo.auth.exception.ContaBloqueadaException;
import com.example.demo.auth.exception.ErroAutenticacaoException;
import com.example.demo.auth.exception.ErroConexaoBancoException;
import com.example.demo.auth.exception.SenhaInvalidaException;
import com.example.demo.auth.exception.UsuarioInexistenteException;
import com.example.demo.auth.repository.UsuarioRepository;

@Service
public class AutenticacaoService {
	public static final int LIMITE_TENTATIVAS_INVALIDAS = 3;

	private final UsuarioRepository repository;
	private final PasswordHashService passwordHashService;

	public AutenticacaoService(UsuarioRepository repository, PasswordHashService passwordHashService) {
		this.repository = repository;
		this.passwordHashService = passwordHashService;
	}

	@Transactional(noRollbackFor = { SenhaInvalidaException.class, ContaBloqueadaException.class })
	public Usuario autenticar(String login, String senha) {
		if (login == null || login.isBlank() || senha == null || senha.isBlank()) {
			throw new CamposObrigatoriosVaziosException("Campos obrigatórios vazios");
		}

		Usuario usuario;
		try {
			usuario = repository.findByLogin(login)
					.orElseThrow(() -> new UsuarioInexistenteException("Usuário inexistente"));
		} catch (DataAccessException e) {
			throw new ErroConexaoBancoException("Erro de conexão com banco", e);
		}

		if (usuario.isBloqueado()) {
			throw new ContaBloqueadaException("Conta bloqueada");
		}

		try {
			if (!passwordHashService.matches(senha, usuario.getSenhaHash())) {
				usuario.registrarFalhaAutenticacao(LIMITE_TENTATIVAS_INVALIDAS);
				repository.save(usuario);
				if (usuario.isBloqueado()) {
					throw new ContaBloqueadaException("Conta bloqueada");
				}
				throw new SenhaInvalidaException("Senha inválida");
			}

			usuario.registrarSucessoAutenticacao();
			return repository.save(usuario);
		} catch (ContaBloqueadaException | SenhaInvalidaException e) {
			throw e;
		} catch (DataAccessException e) {
			throw new ErroConexaoBancoException("Erro de conexão com banco", e);
		} catch (RuntimeException e) {
			throw new ErroAutenticacaoException("Erro de autenticação", e);
		}
	}
}
