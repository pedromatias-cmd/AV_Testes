package com.example.demo.auth.dto;

import com.example.demo.auth.domain.NivelUsuario;

public record AuthResponse(Long id, String nome, String login, String email, NivelUsuario nivel) {
}
