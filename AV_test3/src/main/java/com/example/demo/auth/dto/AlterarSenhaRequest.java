package com.example.demo.auth.dto;

public record AlterarSenhaRequest(String login, String senhaAtual, String novaSenha) {
}
