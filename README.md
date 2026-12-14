# Simulador de elevadores

Projeto final de Fundamentos de Programação, feito a partir do enunciado (versão 3).

## Como abrir no IntelliJ IDEA

1. Extraia a pasta `FP_Projeto_201902549`.
2. No IntelliJ, clique em Open e escolha essa pasta.
3. Se ele pedir, configure um JDK.
4. Rode a classe `MainApp`.

## Estrutura

```text
FP_Projeto_201902549/
└── src/
    └── pt/ips/elevators/
        ├── ElevatorState.java  estados do elevador
        ├── Person.java         pessoa que usa o elevador
        ├── Floor.java          andar com a fila de pessoas
        ├── Elevator.java       elevador e máquina de estados
        ├── Building.java       prédio: andares, elevadores, menu e relógio
        └── MainApp.java        main, nomes do grupo e política dos elevadores
```

Para entender o código, leia as classes nesta ordem, da mais simples para a mais complexa. Dentro de cada classe os métodos também vão do mais simples (getters, `show...`) para o mais difícil: em `Elevator` o último é `step()`, e em `Building` o último é `menu()`.

## O que falta fazer

Os pontos que faltam estão marcados com `TODO` no código:

- `Building.generateRandomPerson()`: a regra dos 40% e um jeito de desligá-la para testar só com pedidos digitados (o by pass do enunciado).
- `Building.showStatistics()`: mostrar quantas pessoas estão esperando e o tempo médio de espera.
- `Elevator.disembarkPerson()`: guardar o tempo de espera de quem desembarca, para calcular essa média.
- `MainApp`: colocar nomes, números de estudante e laboratório no cabeçalho, e explicar a regra dos 40% na política.
