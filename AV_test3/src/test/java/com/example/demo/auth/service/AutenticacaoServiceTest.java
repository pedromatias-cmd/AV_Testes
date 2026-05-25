package com.example.demo.auth.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.auth.domain.NivelUsuario;
import com.example.demo.auth.domain.Usuario;
import com.example.demo.auth.exception.CamposObrigatoriosVaziosException;
import com.example.demo.auth.exception.ContaBloqueadaException;
import com.example.demo.auth.exception.SenhaInvalidaException;
import com.example.demo.auth.exception.UsuarioInexistenteException;
import com.example.demo.auth.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class AutenticacaoServiceTest {
	@Mock
	private UsuarioRepository repository;

	@Mock
	private PasswordHashService passwordHashService;

	@InjectMocks
	private AutenticacaoService service;

	@Captor
	private ArgumentCaptor<Usuario> usuarioCaptor;

	@Test
	void deveRejeitarCamposObrigatoriosVazios() {
		assertThrows(CamposObrigatoriosVaziosException.class, () -> service.autenticar("", ""));
	}

	@Test
	void deveLancarUsuarioInexistente() {
		when(repository.findByLogin("x")).thenReturn(Optional.empty());
		assertThrows(UsuarioInexistenteException.class, () -> service.autenticar("x", "y"));
	}

	@Test
	void deveBloquearAposTresTentativasInvalidas() {
		Usuario usuario = new Usuario("Nome", "login", "a@b.com", "hash", NivelUsuario.CLIENTE);
		when(repository.findByLogin("login")).thenReturn(Optional.of(usuario));
		when(passwordHashService.matches(eq("errada"), any())).thenReturn(false);
		when(repository.save(usuarioCaptor.capture())).thenAnswer(inv -> inv.getArgument(0));

		assertThrows(SenhaInvalidaException.class, () -> service.autenticar("login", "errada"));
		assertThrows(SenhaInvalidaException.class, () -> service.autenticar("login", "errada"));
		assertThrows(ContaBloqueadaException.class, () -> service.autenticar("login", "errada"));

		Usuario salvo = usuarioCaptor.getValue();
		assertEquals(3, salvo.getTentativasInvalidas());
	}

	@Test
	void deveResetarTentativasAoLogarComSucesso() {
		Usuario usuario = new Usuario("Nome", "login", "a@b.com", "hash", NivelUsuario.CLIENTE);
		usuario.registrarFalhaAutenticacao(AutenticacaoService.LIMITE_TENTATIVAS_INVALIDAS);
		usuario.registrarFalhaAutenticacao(AutenticacaoService.LIMITE_TENTATIVAS_INVALIDAS);

		when(repository.findByLogin("login")).thenReturn(Optional.of(usuario));
		when(passwordHashService.matches(eq("certa"), any())).thenReturn(true);
		when(repository.save(usuarioCaptor.capture())).thenAnswer(inv -> inv.getArgument(0));

		Usuario autenticado = service.autenticar("login", "certa");
		assertEquals(0, autenticado.getTentativasInvalidas());
	}
}

