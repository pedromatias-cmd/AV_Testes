package com.example.demo.auth.dto;

import com.example.demo.auth.domain.NivelUsuario;

public record CadastroUsuarioRequest(String nome, String login, String senha, String email, NivelUsuario nivel) {
}
