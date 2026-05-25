package com.example.demo.auth.exception;

public class UsuarioInexistenteException extends RuntimeException {
	public UsuarioInexistenteException(String message) {
		super(message);
	}
}
