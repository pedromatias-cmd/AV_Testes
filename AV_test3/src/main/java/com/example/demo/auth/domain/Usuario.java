package com.example.demo.auth.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nome;

	@Column(nullable = false, unique = true)
	private String login;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private String senhaHash;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private NivelUsuario nivel;

	@Column(nullable = false)
	private int tentativasInvalidas;

	@Column(nullable = false)
	private boolean bloqueado;

	protected Usuario() {
	}

	public Usuario(String nome, String login, String email, String senhaHash, NivelUsuario nivel) {
		this.nome = nome;
		this.login = login;
		this.email = email;
		this.senhaHash = senhaHash;
		this.nivel = nivel;
		this.tentativasInvalidas = 0;
		this.bloqueado = false;
	}

	public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenhaHash() {
		return senhaHash;
	}

	public void setSenhaHash(String senhaHash) {
		this.senhaHash = senhaHash;
	}

	public NivelUsuario getNivel() {
		return nivel;
	}

	public void setNivel(NivelUsuario nivel) {
		this.nivel = nivel;
	}

	public int getTentativasInvalidas() {
		return tentativasInvalidas;
	}

	public boolean isBloqueado() {
		return bloqueado;
	}

	public void registrarFalhaAutenticacao(int limite) {
		this.tentativasInvalidas++;
		if (this.tentativasInvalidas >= limite) {
			this.bloqueado = true;
		}
	}

	public void registrarSucessoAutenticacao() {
		this.tentativasInvalidas = 0;
	}
}
