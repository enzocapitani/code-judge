# code-judge

Motor de correção automática de código (no estilo Beecrowd) desenvolvido para um projeto pessoal.
A ideia é receber uma submissão em C++, compilar, executar contra casos de teste e devolver um veredito.

> Projeto de estudo: estou construindo do zero para entender como um juiz online funciona por baixo.

## Status

🚧 **Fase 1 em andamento**

- [x] Verifica se o arquivo `.cpp` existe antes de compilar
- [x] Compila a submissão com `g++` a partir do Java (`ProcessBuilder`)
- [x] Captura a saída do compilador e o código de saída
- [ ] Executa o binário contra casos de teste (`N.in` / `N.out`)
- [ ] Compara a saída e gera o veredito

## Vereditos previstos

| Veredito | Significado |
|---|---|
| Accepted | Saída igual à esperada em todos os casos |
| Wrong Answer | Saída diferente da esperada |
| Compilation Error | O código não compilou |
| Runtime Error | O programa terminou com erro durante a execução |
| Time Limit Exceeded | Passou do limite de tempo *(Fase 2)* |

## Tecnologias

- **Java** (sem frameworks nesta fase)
- **C++** como linguagem das submissões (compiladas com `g++`)
- Futuramente: **Docker**, **Spring Boot** e **MySQL**

## Estrutura

    src/
      App.java                  # ponto de entrada: valida, compila e mostra o resultado
      exceptions/               # exceções próprias do juiz
    cpp-codes/                  # códigos C++ usados para teste

## Requisitos

- JDK (versão 11 ou superior)
- `g++` disponível no PATH

## Como rodar

_(em construção)_

## Roadmap

1. **Fase 1:** CLI em Java: compilar, executar contra casos de teste e comparar a saída
2. **Fase 2:** limite de tempo, medição de tempo e cuidado com o buffer de saída
3. **Fase 3:** isolamento com Docker (sem rede, limites de memória, processos e saída, usuário não-root)
4. **Fase 4:** API com Spring Boot + MySQL, fila e worker assíncrono
5. **Fase 5:** integração com o frontend do meu projeto pessoal e métricas de desempenho

## Autor

Enzo Capitani: estudante de Ciência da Computação - Unifap (Universidade Federal do Amapá)