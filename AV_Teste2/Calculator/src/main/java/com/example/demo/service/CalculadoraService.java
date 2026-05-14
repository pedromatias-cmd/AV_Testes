package com.example.demo.service;

import com.example.demo.model.Operacao;
import com.example.demo.repository.OperacaoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CalculadoraService {

	private final OperacaoRepository operacaoRepository;

	public CalculadoraService(OperacaoRepository operacaoRepository) {
		this.operacaoRepository = operacaoRepository;
	}

	public Operacao processarCalculo(Double val1, Double val2, String operacao) {
		Double resultado = null;
		String falha = null;

		try {
			if (val1 == null || (val2 == null && !operacao.equalsIgnoreCase("raiz"))) {
				falha = "Parâmetros de entrada ausentes.";
			} else {
				switch (operacao.toLowerCase()) {
					case "soma" -> resultado = val1 + val2;
					case "subtracao" -> resultado = val1 - val2;
					case "multiplicacao" -> resultado = val1 * val2;
					case "divisao" -> {
						if (val2 == 0) falha = "Impossível dividir por zero.";
						else resultado = val1 / val2;
					}
					case "porcentagem" -> resultado = (val1 * val2) / 100.0;
					case "potenciacao" -> resultado = Math.pow(val1, val2);
					case "raiz" -> {
						if (val1 < 0) falha = "Valor negativo para raiz quadrada.";
						else resultado = Math.sqrt(val1);
					}
					default -> falha = "A operação '" + operacao + "' não é suportada.";
				}
			}
		} catch (Exception e) {
			falha = "Falha sistêmica: " + e.getMessage();
		}

		Operacao registro = (falha != null)
				? new Operacao(val1, val2, operacao, falha, LocalDateTime.now())
				: new Operacao(val1, val2, operacao, resultado, LocalDateTime.now());

		return operacaoRepository.save(registro);
	}

	public List<Operacao> obterTodosRegistros() {
		return operacaoRepository.findAll();
	}

	public void limparBaseDeDados() {
		operacaoRepository.deleteAll();
	}
}