# Plano de Teste Caixa Preta - Calculadora Web

**Aluno:** [Seu Nome]  
**Turma:** [Sua Turma]  
**Data:** 13/05/2026  
**Professor:** [Nome do Professor]

## 1. Introdução
Este documento descreve o plano de testes caixa preta para a aplicação Calculadora Web, focando nos requisitos funcionais (RF01 a RF10).

## 2. Casos de Teste

| ID | Requisito | Entrada | Resultado Esperado | Status |
|----|-----------|---------|--------------------|--------|
| CT01 | RF01 | 5 + 5 | Resultado = 10 | Sucesso |
| CT02 | RF02 | 10 - 2 | Resultado = 8 | Sucesso |
| CT03 | RF03 | 2 * 5 | Resultado = 10 | Sucesso |
| CT04 | RF04 | 20 / 4 | Resultado = 5 | Sucesso |
| CT05 | RF05 | 10 / 0 | Mensagem: "Impossível dividir por zero." | Sucesso |
| CT06 | RF06 | abc + 5 | Entrada inválida (Bloqueado pela UI) | Sucesso |
| CT07 | RF07 | -5 + 2 | Resultado = -3 | Sucesso |
| CT08 | RF08 | 2.5 * 2 | Resultado = 5.0 | Sucesso |
| CT09 | RF09/10 | Realizar cálculo | Operação listada no histórico | Sucesso |
| CT10 | Bônus | 2 ^ 3 | Resultado = 8 | Sucesso |
| CT11 | Bônus | √16 | Resultado = 4 | Sucesso |
| CT12 | Bônus | Limpar Tudo | Histórico vazio | Sucesso |

## 3. Conclusão
Todos os testes foram executados com sucesso, validando a integridade das operações matemáticas e a persistência dos dados no banco H2.
