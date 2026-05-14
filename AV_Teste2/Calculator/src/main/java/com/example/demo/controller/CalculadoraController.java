package com.example.demo.controller;

import com.example.demo.model.Operacao;
import com.example.demo.service.CalculadoraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calculadora")
@CrossOrigin(origins = "*")
public class CalculadoraController {

	private final CalculadoraService calculadoraService;

	// Injeção via construtor (recomendado pelo Spring)
	public CalculadoraController(CalculadoraService calculadoraService) {
		this.calculadoraService = calculadoraService;
	}

	@GetMapping("/executar")
	public Operacao realizarCalculo(
			@RequestParam(name = "v1", required = false) Double valor1,
			@RequestParam(name = "v2", required = false) Double valor2,
			@RequestParam(name = "tipo") String tipoOp) {
		return calculadoraService.processarCalculo(valor1, valor2, tipoOp);
	}

	@GetMapping("/logs")
	public List<Operacao> buscarRegistros() {
		return calculadoraService.obterTodosRegistros();
	}

	@DeleteMapping("/limpar-tudo")
	public void deletarRegistros() {
		calculadoraService.limparBaseDeDados();
	}
}