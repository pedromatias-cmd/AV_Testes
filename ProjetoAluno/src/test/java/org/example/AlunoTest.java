package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {

    @Test
    void calcularMedia() {
        Aluno aluno = new Aluno();
        double media = aluno.calcularMedia(8,6);
        assertEquals(7, media);
    }

    @Test
    void verificarMedia() {
        Aluno aluno = new Aluno();
        String resultado = aluno.verificarMedia(7);
        assertEquals("Aprovado", resultado);
    }

    @Test
    void soma() {
        Aluno aluno = new Aluno();
        double soma = aluno.soma(2,3);
        assertEquals(5, soma);
    }

    @Test
    void subtracao() {
        Aluno aluno = new Aluno();
        double subtracao = aluno.subtracao(5,2);
        assertEquals(3, subtracao);
    }

    @Test
    void multiplicacao() {
        Aluno aluno = new Aluno();
        double multiplicacao = aluno.multiplicacao(4,3);
        assertEquals(12, multiplicacao);
    }

    @Test
    void divisao() {
        Aluno aluno = new Aluno();
        double divisao = aluno.divisao(10,2);
        assertEquals(5, divisao);
    }

    @Test
    void somaNegativos() {
        Aluno aluno = new Aluno();
        double soma = aluno.somaNegativos(-2,3);
        assertEquals(1, soma);
    }

    @Test
    void divisaoDecimais() {
        Aluno aluno = new Aluno();
        double divisaoDecimais = aluno.divisao(2.5,2);
        assertEquals(1.25, divisaoDecimais);
    }
}