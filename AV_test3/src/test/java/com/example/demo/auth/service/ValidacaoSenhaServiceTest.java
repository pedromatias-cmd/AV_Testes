package com.example.demo.auth.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidacaoSenhaServiceTest {
	private final ValidacaoSenhaService service = new ValidacaoSenhaService();

	@Test
	void deveAceitarSenhaValida() {
		assertTrue(service.validarSenha("Java@12345"));
	}

	@Test
	void deveRejeitarSenhaNula() {
		assertFalse(service.validarSenha(null));
	}

	@Test
	void deveRejeitarSenhaVazia() {
		assertFalse(service.validarSenha("   "));
	}

	@Test
	void deveRejeitarSenhaCurta() {
		assertFalse(service.validarSenha("Aa@1234"));
	}

	@Test
	void deveRejeitarSenhaLonga() {
		assertFalse(service.validarSenha("Abcdef@123456"));
	}

	@Test
	void deveRejeitarSemNumero() {
		assertFalse(service.validarSenha("Java@SenhaA"));
	}

	@Test
	void deveRejeitarSemLetra() {
		assertFalse(service.validarSenha("123456@7890"));
	}

	@Test
	void deveRejeitarSemEspecial() {
		assertFalse(service.validarSenha("Java1234567"));
	}
}

