package org.example;

public class Aluno {
    public double calcularMedia(double nota1, double nota2){
        return (nota1+nota2) /2;
    }
    public String verificarMedia(double media) {
        if (media >= 7){
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }
    public double soma(double numero1, double numero2){
        return numero1+numero2;
    }
    public double subtracao(double numero1, double numero2){
        return numero1-numero2;
    }
    public double multiplicacao(double numero1, double numero2){
        return numero1*numero2;
    }
    public double divisao(double numero1, double numero2){
        if (numero2 ==0) {
            throw new ArithmeticException("Divisão por 0");

        }
        return numero1/numero2;
    }
    public double somaNegativos(double numero1, double numero2){
        return numero1 + numero2;
    }
    public double divisaoDecimais(double numero1, double numero2){
        return Math.round((numero1 / numero2) * 100.0) / 100.0;
    }
}
