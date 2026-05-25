package com.example.demo.auth.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.auth.domain.NivelUsuario;
import com.example.demo.auth.domain.Usuario;
import com.example.demo.auth.exception.CamposObrigatoriosVaziosException;
import com.example.demo.auth.exception.SenhaInvalidaException;
import com.example.demo.auth.exception.UsuarioJaExisteException;
import com.example.demo.auth.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {
	@Mock
	private UsuarioRepository repository;

	@Mock
	private PasswordHashService passwordHashService;

	private final ValidacaoSenhaService validacaoSenhaService = new ValidacaoSenhaService();

	@Captor
	private ArgumentCaptor<Usuario> usuarioCaptor;

	@Test
	void deveRejeitarCamposObrigatoriosVazios() {
		UsuarioService service = new UsuarioService(repository, validacaoSenhaService, passwordHashService);
		assertThrows(CamposObrigatoriosVaziosException.class,
				() -> service.cadastrar("", "login", "Java@12345", "a@b.com", NivelUsuario.CLIENTE));
	}

	@Test
	void deveRejeitarSenhaForaDasRegras() {
		UsuarioService service = new UsuarioService(repository, validacaoSenhaService, passwordHashService);
		assertThrows(SenhaInvalidaException.class,
				() -> service.cadastrar("Nome", "login", "123", "a@b.com", NivelUsuario.CLIENTE));
	}

	@Test
	void deveRejeitarLoginDuplicado() {
		UsuarioService service = new UsuarioService(repository, validacaoSenhaService, passwordHashService);
		when(repository.findByLogin("login")).thenReturn(Optional.of(new Usuario("N", "login", "a@b.com", "h", NivelUsuario.CLIENTE)));
		assertThrows(UsuarioJaExisteException.class,
				() -> service.cadastrar("Nome", "login", "Java@12345", "a@b.com", NivelUsuario.CLIENTE));
	}

	@Test
	void deveCadastrarComNivelPadraoQuandoNulo() {
		UsuarioService service = new UsuarioService(repository, validacaoSenhaService, passwordHashService);
		when(repository.findByLogin("login")).thenReturn(Optional.empty());
		when(passwordHashService.hash("Java@12345")).thenReturn("hash");
		when(repository.save(usuarioCaptor.capture())).thenAnswer(inv -> {
			Usuario u = inv.getArgument(0);
			return u;
		});

		Usuario usuario = service.cadastrar("Nome", "login", "Java@12345", "a@b.com", null);
		assertNotNull(usuario);
		assertEquals(NivelUsuario.CLIENTE, usuarioCaptor.getValue().getNivel());
	}
}
