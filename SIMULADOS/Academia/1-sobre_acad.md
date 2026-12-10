# Simulado 2GQ – Programação Orientada a Objetos em Java

**UNICAP – Curso de Ciências da Computação (C3)**

## Sobre o projeto

Este projeto foi desenvolvido como resolução do Simulado 2GQ, utilizando a linguagem Java e os conceitos de Programação Orientada a Objetos (POO).

O simulado apresenta um sistema de gerenciamento de academia, no qual os alunos possuem planos de mensalidade, registram seus horários de treino e calculam a quantidade de calorias gastas durante as atividades.

O objetivo é desenvolver um programa utilizando interfaces, classes abstratas, herança, implementação de métodos e tratamento de exceções.

## Questões do simulado

### Questão 1 – Criar uma interface

Foi solicitada a criação de uma interface contendo dois métodos:

- `tempoDeTreino()`: responsável por registrar o tempo de treino, podendo lançar uma exceção caso o horário seja inválido.
- `calorias()`: responsável por calcular a quantidade de calorias gastas.

A interface funciona como um contrato, determinando quais métodos deverão ser implementados pela classe que utilizá-la.

### Questão 2 – Criar uma classe abstrata Usuario

Foi solicitada a criação de uma classe abstrata chamada `Usuario`, contendo os seguintes atributos:

- `login`: identificação do usuário.
- `senha`: senha de acesso.
- `plano`: plano contratado na academia.
- `mensalidade`: valor da mensalidade.

Também foi criado o método abstrato `calcularMensalidade()`, que deverá ser implementado pela classe que herdar de Usuario.

A classe é abstrata porque representa um modelo geral de usuário, servindo como base para outras classes.

### Questão 3 – Criar uma exceção personalizada

Foi solicitada a criação da exceção `HorarioInvalidoException`.

Ela é utilizada no método `tempoDeTreino()` para informar quando algum dos horários recebidos é inválido.

A academia funciona das 05:00 às 22:00. Portanto, horários fora desse intervalo ou com horário final anterior ou igual ao inicial devem gerar uma exceção.

### Questão 4 – Criar a classe Aluno

Foi solicitada a criação da classe `Aluno`, que herda da classe `Usuario` e implementa a interface `Treinamento`.

A classe possui três atributos adicionais:

- `horasTotaisTreino`: quantidade total de horas acumuladas de treino.
- `horasDiariasTreino`: quantidade de horas de treino registradas no dia.
- `caloriasDiarias`: quantidade de calorias calculadas.

A classe implementa três comportamentos principais:

**1. Calcular mensalidade**

O valor é definido de acordo com o plano contratado:

| Plano | Mensalidade |
|---|---:|
| Mensal | R$ 100 |
| Anual | R$ 80 |
| Especial | R$ 55 |

O método verifica qual plano o aluno possui e atualiza o valor da mensalidade.

**2. Tempo de treino**

Recebe dois valores inteiros, representando a hora de início e a hora de término do treino.

O método verifica se os horários estão dentro do funcionamento da academia. Caso sejam inválidos, lança a exceção personalizada.

Se os horários estiverem corretos, calcula a diferença entre eles, incrementa as horas totais de treino e atualiza as horas diárias.

**3. Calorias**

Utiliza a quantidade total de horas de treino para calcular as calorias gastas.

A regra estabelecida pelo simulado é de 500 KCal por hora de treino.

O resultado é armazenado no atributo `caloriasDiarias`.

## Explicação das classes

### Treinamento.java

É a interface responsável por definir os comportamentos relacionados aos treinos.

Ela possui os métodos `tempoDeTreino()` e `calorias()`.

A classe `Aluno` implementa essa interface utilizando `implements`, sendo obrigada a fornecer o funcionamento dos métodos definidos nela.

### Usuario.java

É a classe abstrata responsável por representar um usuário da academia.

Possui os atributos de login, senha, plano e mensalidade.

Também possui o método abstrato `calcularMensalidade()`, que deverá ser implementado pela classe filha.

Como é uma classe abstrata, não pode ser instanciada diretamente.

### HorarioInvalidoException.java

É a classe responsável por representar uma exceção personalizada.

Ela herda da classe `Exception` do Java e recebe uma mensagem pelo construtor.

Quando um horário inválido é informado no registro do treino, essa exceção é lançada utilizando `throw`.

### Aluno.java

É a classe que representa os alunos da academia.

Ela herda os atributos e comportamentos de `Usuario` utilizando `extends` e implementa os métodos da interface `Treinamento` utilizando `implements`.

É responsável por calcular a mensalidade, registrar os horários de treino, atualizar as horas acumuladas e calcular as calorias gastas.

Também utiliza `@Override` para implementar e sobrescrever os métodos herdados ou definidos na interface.

### Main.java

É a classe principal utilizada para executar e testar o programa.

Nela é criado um objeto da classe `Aluno`, são definidos seus dados iniciais e são executados os métodos de cálculo da mensalidade, registro de treino e cálculo de calorias.

Também utiliza `try/catch` para tratar possíveis exceções durante o registro dos horários.

## Conceitos de Java utilizados

| Conceito | Aplicação no projeto |
|---|---|
| Classes e objetos | Representação dos usuários e alunos |
| Encapsulamento | Atributos privados (`private`) |
| Construtores | Inicialização dos objetos |
| Getters e Setters | Acesso e alteração dos atributos |
| Interface | `Treinamento` |
| `implements` | Implementação da interface pela classe Aluno |
| Classe abstrata | `Usuario` |
| `extends` | Herança de Usuario pela classe Aluno |
| `super()` | Chamada ao construtor da classe pai |
| `@Override` | Implementação dos métodos |
| Exceção personalizada | `HorarioInvalidoException` |
| `throw` | Lançamento de uma exceção |
| `throws` | Declaração de uma possível exceção |
| `try/catch` | Tratamento de horários inválidos |
| `if/else` | Verificação de planos e horários |

## Estrutura do projeto

```text
SIMULADOS/
│
├── Academia/
│   ├── 1-sobre_acad.md
│   ├── Treinamento.java
│   ├── HorarioInvalidoException.java
│   ├── Usuario.java
│   ├── Aluno.java
│   └── Main.java
│
└── README.md
```