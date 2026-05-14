package com.example.demo;

import com.example.demo.model.Operacao;
import com.example.demo.service.CalculadoraService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class CalculadoraServiceTest {

    @Autowired
    private CalculadoraService service;

    @Test
    void testSoma() {
        Operacao op = service.processarCalculo(5.0, 5.0, "soma");
        assertEquals(10.0, op.getValorResultante());
        assertNull(op.getMensagemErro());
    }

    @Test
    void testSubtracao() {
        Operacao op = service.processarCalculo(10.0, 2.0, "subtracao");
        assertEquals(8.0, op.getValorResultante());
        assertNull(op.getMensagemErro());
    }

    @Test
    void testMultiplicacao() {
        Operacao op = service.processarCalculo(2.0, 5.0, "multiplicacao");
        assertEquals(10.0, op.getValorResultante());
        assertNull(op.getMensagemErro());
    }

    @Test
    void testDivisao() {
        Operacao op = service.processarCalculo(20.0, 4.0, "divisao");
        assertEquals(5.0, op.getValorResultante());
        assertNull(op.getMensagemErro());
    }

    @Test
    void testDivisaoPorZero() {
        Operacao op = service.processarCalculo(10.0, 0.0, "divisao");
        assertNull(op.getValorResultante());
        assertEquals("Impossível dividir por zero.", op.getMensagemErro());
    }

    @Test
    void testSomaNegativos() {
        Operacao op = service.processarCalculo(-5.0, 2.0, "soma");
        assertEquals(-3.0, op.getValorResultante());
    }

    @Test
    void testMultiplicacaoDecimais() {
        Operacao op = service.processarCalculo(2.5, 2.0, "multiplicacao");
        assertEquals(5.0, op.getValorResultante());
    }

    @Test
    void testPotenciacao() {
        Operacao op = service.processarCalculo(2.0, 3.0, "potenciacao");
        assertEquals(8.0, op.getValorResultante());
    }

    @Test
    void testRaizQuadrada() {
        Operacao op = service.processarCalculo(16.0, null, "raiz");
        assertEquals(4.0, op.getValorResultante());
    }

    @Test
    void testRaizQuadradaNegativa() {
        Operacao op = service.processarCalculo(-1.0, null, "raiz");
        assertNull(op.getValorResultante());
        assertEquals("Valor negativo para raiz quadrada.", op.getMensagemErro());
    }

    @Test
    void testPorcentagem() {
        Operacao op = service.processarCalculo(100.0, 10.0, "porcentagem");
        assertEquals(10.0, op.getValorResultante());
    }
}
