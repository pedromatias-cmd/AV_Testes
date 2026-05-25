package com.example.demo.auth.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.demo.auth.repository.UsuarioRepository;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerIntegrationTest {
	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private UsuarioRepository usuarioRepository;

	@BeforeEach
	void setup() {
		usuarioRepository.deleteAll();
	}

	@Test
	void cadastroELoginComCredenciaisValidas() {
		HttpStatus cadastro = postStatus("/api/auth/cadastro", Map.of(
				"nome", "Fulano",
				"login", "fulano",
				"email", "fulano@teste.com",
				"senha", "Java@12345",
				"nivel", "CLIENTE"));
		assertEquals(HttpStatus.CREATED, cadastro);

		HttpStatus login = postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Java@12345"));
		assertEquals(HttpStatus.OK, login);
	}

	@Test
	void deveBloquearAposTresTentativasInvalidas() {
		postStatus("/api/auth/cadastro", Map.of(
				"nome", "Fulano",
				"login", "fulano",
				"email", "fulano@teste.com",
				"senha", "Java@12345",
				"nivel", "CLIENTE"));

		assertEquals(HttpStatus.UNAUTHORIZED, postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Errada@1234")));
		assertEquals(HttpStatus.UNAUTHORIZED, postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Errada@1234")));
		assertEquals(HttpStatus.LOCKED, postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Errada@1234")));
		assertEquals(HttpStatus.LOCKED, postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Java@12345")));
	}

	@Test
	void deveAlterarSenha() {
		postStatus("/api/auth/cadastro", Map.of(
				"nome", "Fulano",
				"login", "fulano",
				"email", "fulano@teste.com",
				"senha", "Java@12345",
				"nivel", "CLIENTE"));

		HttpStatus alterar = postStatus("/api/auth/alterar-senha", Map.of(
				"login", "fulano",
				"senhaAtual", "Java@12345",
				"novaSenha", "Nova@12345"));
		assertEquals(HttpStatus.NO_CONTENT, alterar);

		assertEquals(HttpStatus.OK, postStatus("/api/auth/login", Map.of("login", "fulano", "senha", "Nova@12345")));
	}

	private HttpStatus postStatus(String path, Map<String, Object> body) {
		try {
			int statusCode = mockMvc
					.perform(post(path).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(body)))
					.andReturn()
					.getResponse()
					.getStatus();
			return HttpStatus.valueOf(statusCode);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
