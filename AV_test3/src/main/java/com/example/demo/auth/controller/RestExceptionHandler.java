package com.example.demo.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.auth.exception.CamposObrigatoriosVaziosException;
import com.example.demo.auth.exception.ContaBloqueadaException;
import com.example.demo.auth.exception.ErroAutenticacaoException;
import com.example.demo.auth.exception.ErroConexaoBancoException;
import com.example.demo.auth.exception.SenhaInvalidaException;
import com.example.demo.auth.exception.UsuarioInexistenteException;
import com.example.demo.auth.exception.UsuarioJaExisteException;

@RestControllerAdvice
public class RestExceptionHandler {
	@ExceptionHandler(CamposObrigatoriosVaziosException.class)
	public ResponseEntity<ApiError> camposObrigatorios(CamposObrigatoriosVaziosException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(UsuarioInexistenteException.class)
	public ResponseEntity<ApiError> usuarioInexistente(UsuarioInexistenteException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(UsuarioJaExisteException.class)
	public ResponseEntity<ApiError> usuarioJaExiste(UsuarioJaExisteException e) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(SenhaInvalidaException.class)
	public ResponseEntity<ApiError> senhaInvalida(SenhaInvalidaException e) {
		HttpStatus status = e.getMessage() != null && e.getMessage().contains("regras") ? HttpStatus.BAD_REQUEST
				: HttpStatus.UNAUTHORIZED;
		return ResponseEntity.status(status).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(ContaBloqueadaException.class)
	public ResponseEntity<ApiError> contaBloqueada(ContaBloqueadaException e) {
		return ResponseEntity.status(HttpStatus.LOCKED).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(ErroConexaoBancoException.class)
	public ResponseEntity<ApiError> erroBanco(ErroConexaoBancoException e) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(new ApiError(e.getMessage()));
	}

	@ExceptionHandler(ErroAutenticacaoException.class)
	public ResponseEntity<ApiError> erroAutenticacao(ErroAutenticacaoException e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiError(e.getMessage()));
	}

	public record ApiError(String erro) {
	}
}
