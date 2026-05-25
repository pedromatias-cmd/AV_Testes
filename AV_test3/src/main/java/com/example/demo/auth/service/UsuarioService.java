package com.example.demo.auth.service;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.auth.domain.NivelUsuario;
import com.example.demo.auth.domain.Usuario;
import com.example.demo.auth.exception.CamposObrigatoriosVaziosException;
import com.example.demo.auth.exception.ErroConexaoBancoException;
import com.example.demo.auth.exception.SenhaInvalidaException;
import com.example.demo.auth.exception.UsuarioInexistenteException;
import com.example.demo.auth.exception.UsuarioJaExisteException;
import com.example.demo.auth.repository.UsuarioRepository;

@Service
public class UsuarioService {
	private final UsuarioRepository repository;
	private final ValidacaoSenhaService validacaoSenhaService;
	private final PasswordHashService passwordHashService;

	public UsuarioService(
			UsuarioRepository repository,
			ValidacaoSenhaService validacaoSenhaService,
			PasswordHashService passwordHashService) {
		this.repository = repository;
		this.validacaoSenhaService = validacaoSenhaService;
		this.passwordHashService = passwordHashService;
	}

	@Transactional
	public Usuario cadastrar(String nome, String login, String senha, String email, NivelUsuario nivel) {
		if (nome == null || nome.isBlank() || login == null || login.isBlank() || senha == null || senha.isBlank()) {
			throw new CamposObrigatoriosVaziosException("Campos obrigatórios vazios");
		}
		if (!validacaoSenhaService.validarSenha(senha)) {
			throw new SenhaInvalidaException("Senha não atende às regras");
		}

		try {
			if (repository.findByLogin(login).isPresent()) {
				throw new UsuarioJaExisteException("Login já cadastrado");
			}
			String senhaHash = passwordHashService.hash(senha);
			Usuario usuario = new Usuario(nome, login, email, senhaHash, nivel == null ? NivelUsuario.CLIENTE : nivel);
			return repository.save(usuario);
		} catch (DataIntegrityViolationException e) {
			throw new UsuarioJaExisteException("Login já cadastrado");
		} catch (DataAccessException e) {
			throw new ErroConexaoBancoException("Erro de conexão com banco", e);
		}
	}

	@Transactional
	public void alterarSenha(String login, String senhaAtual, String novaSenha) {
		if (login == null || login.isBlank() || senhaAtual == null || senhaAtual.isBlank() || novaSenha == null
				|| novaSenha.isBlank()) {
			throw new CamposObrigatoriosVaziosException("Campos obrigatórios vazios");
		}
		if (!validacaoSenhaService.validarSenha(novaSenha)) {
			throw new SenhaInvalidaException("Senha não atende às regras");
		}

		Usuario usuario;
		try {
			usuario = repository.findByLogin(login)
					.orElseThrow(() -> new UsuarioInexistenteException("Usuário inexistente"));
		} catch (DataAccessException e) {
			throw new ErroConexaoBancoException("Erro de conexão com banco", e);
		}

		if (!passwordHashService.matches(senhaAtual, usuario.getSenhaHash())) {
			throw new SenhaInvalidaException("Senha inválida");
		}

		try {
			usuario.setSenhaHash(passwordHashService.hash(novaSenha));
			usuario.registrarSucessoAutenticacao();
			repository.save(usuario);
		} catch (DataAccessException e) {
			throw new ErroConexaoBancoException("Erro de conexão com banco", e);
		}
	}
}
