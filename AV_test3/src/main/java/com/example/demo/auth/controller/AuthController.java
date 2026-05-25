package com.example.demo.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.auth.domain.Usuario;
import com.example.demo.auth.dto.AlterarSenhaRequest;
import com.example.demo.auth.dto.AuthResponse;
import com.example.demo.auth.dto.CadastroUsuarioRequest;
import com.example.demo.auth.dto.LoginRequest;
import com.example.demo.auth.service.AutenticacaoService;
import com.example.demo.auth.service.UsuarioService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final UsuarioService usuarioService;
	private final AutenticacaoService autenticacaoService;

	public AuthController(UsuarioService usuarioService, AutenticacaoService autenticacaoService) {
		this.usuarioService = usuarioService;
		this.autenticacaoService = autenticacaoService;
	}

	@PostMapping("/cadastro")
	public ResponseEntity<AuthResponse> cadastro(@RequestBody CadastroUsuarioRequest request) {
		Usuario usuario = usuarioService.cadastrar(
				request.nome(),
				request.login(),
				request.senha(),
				request.email(),
				request.nivel());
		return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(usuario));
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
		Usuario usuario = autenticacaoService.autenticar(request.login(), request.senha());
		return ResponseEntity.ok(toResponse(usuario));
	}

	@PostMapping("/alterar-senha")
	public ResponseEntity<Void> alterarSenha(@RequestBody AlterarSenhaRequest request) {
		usuarioService.alterarSenha(request.login(), request.senhaAtual(), request.novaSenha());
		return ResponseEntity.noContent().build();
	}

	private AuthResponse toResponse(Usuario usuario) {
		return new AuthResponse(
				usuario.getId(),
				usuario.getNome(),
				usuario.getLogin(),
				usuario.getEmail(),
				usuario.getNivel());
	}
}
