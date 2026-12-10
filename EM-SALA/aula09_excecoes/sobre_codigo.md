# Aula 09 — Tratamento de Exceções em Java

## 📚 Objetivo

Este exemplo demonstra como criar e utilizar uma **exceção personalizada** em Java para validar notas de alunos.

O programa utiliza as classes `Aluno`, `Main` e `NotaInvalidaException` para demonstrar como declarar, lançar e tratar exceções.

## 📁 Estrutura do projeto

O código está organizado no pacote `aula09_excecoes`, com três classes:

- **Aluno.java:** representa o aluno e realiza o cálculo da média.
- **Main.java:** executa o programa, chama os métodos e trata as exceções.
- **NotaInvalidaException.java:** define a exceção personalizada para notas inválidas.

## 1. Classe Aluno

A classe `Aluno` possui os seguintes atributos:

- `nome`: nome do aluno.
- `RA`: registro acadêmico.
- `nota`: armazena a média do aluno.

O atributo `nota` é privado e possui métodos `getNota()` e `setNota()` para acessar e modificar seu valor.

### Construtor

O construtor recebe o nome e o RA do aluno:

```java
public Aluno(String nome, String rA) {
    this.nome = nome;
    RA = rA;
}
```

### Método media()

O método `media()` recebe duas notas e verifica se elas estão dentro do intervalo permitido, de 0 a 10.

```java
public void media(double nota1, double nota2)
        throws NotaInvalidaException {
    if ((nota1 > 10.0 || nota1 < 0.0) ||
        (nota2 > 10.0 || nota2 < 0.0)) {

        NotaInvalidaException nie =
            new NotaInvalidaException();

        throw nie;

    } else {
        nota = (nota1 + nota2) / 2;
        System.out.println("A media do aluno e: " + nota);
    }
}
```

**Funcionamento:**

1. Recebe duas notas.
2. Verifica se alguma nota é maior que 10 ou menor que 0.
3. Se encontrar uma nota inválida, cria e lança uma `NotaInvalidaException`.
4. Caso contrário, calcula a média e apresenta o resultado.

O comando `throws` indica que o método pode lançar uma exceção, enquanto `throw` efetivamente lança a exceção.

## 2. Classe NotaInvalidaException

Essa classe cria uma exceção personalizada chamada `NotaInvalidaException`.

```java
public class NotaInvalidaException extends Exception {
    public NotaInvalidaException() {
        super("\nNota inserida invalida, operacao abortada.\n");
    }
}
```

### Herança de Exception

Ao utilizar `extends Exception`, a classe herda o comportamento de uma exceção do Java.

Isso permite criar um tipo específico de erro para situações em que uma nota não atende às regras estabelecidas.

### Construtores

A classe apresenta dois construtores:

- **Sem parâmetros:** apresenta uma mensagem padrão informando que a nota é inválida.
- **Com duas notas:** foi criado para identificar e informar quais notas estão fora do intervalo permitido.

O método `super()` chama o construtor da classe `Exception`, permitindo definir a mensagem que será apresentada por `getMessage()`.

## 3. Classe Main

A classe `Main` executa os testes do programa.

Primeiro, cria um objeto da classe `Aluno`:

```java
Aluno a1 = new Aluno("Pedro", "007");
```

### Primeiro teste: nota inválida

```java
try {
    a1.media(11.0, 7.0);
} catch (NotaInvalidaException nie) {
    System.out.println(nie.getMessage());
} finally {
    System.out.println("\nOperacao finalizada!\n");
}
```

Nesse teste:

- A primeira nota é `11.0`, ultrapassando o limite permitido.
- A exceção `NotaInvalidaException` é lançada.
- O bloco `catch` captura a exceção.
- `getMessage()` apresenta a mensagem definida no construtor da exceção.
- O bloco `finally` executa a mensagem de finalização.

### Segundo teste: notas válidas

```java
try {
    a1.media(7.0, 9.0);
} catch (NotaInvalidaException nie) {
    System.out.println(nie.getMessage());
}
```

Nesse caso, as duas notas são válidas.

O programa calcula:

\[
\frac{7 + 9}{2} = 8
\]

A média apresentada será `8.0`, sem lançar uma exceção.

## 4. Conceitos importantes

| Conceito | Função |
|---|---|
| `extends Exception` | Cria uma exceção personalizada. |
| `throws` | Declara que um método pode lançar uma exceção. |
| `throw` | Lança efetivamente uma exceção. |
| `try` | Delimita o código que pode gerar uma exceção. |
| `catch` | Captura e trata a exceção. |
| `finally` | Executa o bloco de finalização após o tratamento ou a conclusão do `try`. |
| `super()` | Chama o construtor da classe superior. |
| `getMessage()` | Retorna a mensagem associada à exceção. |

## 5. Fluxo de funcionamento

O programa segue três etapas principais:

1. **Declarar:** criar a classe `NotaInvalidaException`.
2. **Lançar:** utilizar `throw` quando uma nota estiver fora do intervalo permitido.
3. **Tratar:** utilizar `try-catch` para capturar a exceção e apresentar sua mensagem.

## 6. Resultado esperado

Considerando os valores utilizados na classe `Main`, o resultado será semelhante a:

```text
Nota inserida invalida, operacao abortada.

Operacao finalizada!

A media do aluno e: 8.0
```