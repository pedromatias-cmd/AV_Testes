package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operacao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "primeiro_valor")
	private Double primeiroValor;
	@Column(name = "segundo_valor")
	private Double segundoValor;
	@Column(name = "tipo_operacao")
	private String tipoOperacao;
	@Column(name = "valor_resultante")
	private Double valorResultante;
	@Column(name = "mensagem_erro")
	private String mensagemErro;
	private LocalDateTime instante;

	public Operacao(Double v1, Double v2, String op, Double res, LocalDateTime agora) {
		this.primeiroValor = v1;
		this.segundoValor = v2;
		this.tipoOperacao = op;
		this.valorResultante = res;
		this.instante = agora;
	}

	public Operacao(Double v1, Double v2, String op, String msg, LocalDateTime agora) {
		this.primeiroValor = v1;
		this.segundoValor = v2;
		this.tipoOperacao = op;
		this.mensagemErro = msg;
		this.instante = agora;
	}
}