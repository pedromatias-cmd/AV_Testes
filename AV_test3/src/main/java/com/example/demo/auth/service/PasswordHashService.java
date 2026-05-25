package com.example.demo.auth.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordHashService {
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public String hash(String senha) {
		return encoder.encode(senha);
	}

	public boolean matches(String senha, String hash) {
		return encoder.matches(senha, hash);
	}
}
