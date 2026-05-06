# AV_Testes 
# 📘 Projeto Aluno - Operações Matemáticas e Média

## 📌 Descrição
Este projeto em Java implementa uma classe chamada `Aluno`, responsável por realizar:

- Cálculo de média
- Verificação de aprovação
- Operações matemáticas básicas
- Divisão com arredondamento para duas casas decimais

O projeto também inclui testes unitários utilizando **JUnit 5**.

---

## 🧱 Estrutura do Projeto


src/
└── main/
└── java/
└── org/example/
└── Aluno.java
└── test/
└── java/
└── org/example/
└── AlunoTest.java 

---

## 🔧 Funcionalidades

### 📊 Cálculo de Média
```java
calcularMedia(double nota1, double nota2) 
✅ Verificação de Aprovação
verificarMedia(double media)
Média ≥ 7 → Aprovado
Média < 7 → Reprovado  
➕ Soma
soma(double numero1, double numero2)
➖ Subtração
subtracao(double numero1, double numero2)
✖️ Multiplicação
multiplicacao(double numero1, double numero2)
➗ Divisão
divisao(double numero1, double numero2)

Lança exceção em caso de divisão por zero.

➕ Soma com Números Negativos
somaNegativos(double numero1, double numero2)
🔢 Divisão com 2 Casas Decimais
divisaoDecimais(double numero1, double numero2)

Realiza arredondamento para duas casas decimais utilizando:

Math.round((numero1 / numero2) * 100.0) / 100.0
🧪 Testes Unitários

O projeto utiliza JUnit 5 para validação das funcionalidades.

✔️ Cobertura de testes:
Cálculo de média
Verificação de aprovação
Soma
Subtração
Multiplicação
Divisão
Soma com negativos
Divisão com casas decimais
⚠️ Regra de Negócio Importante
Não é permitido dividir por zero:
throw new ArithmeticException("Divisão por 0");
🚀 Como executar
Clone o repositório:
git clone https://github.com/seu-usuario/seu-repositorio.git
Abra em uma IDE (IntelliJ, Eclipse, VS Code)
Execute os testes:
Clique com botão direito em AlunoTest
Run Tests

