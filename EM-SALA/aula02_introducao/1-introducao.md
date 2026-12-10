# Aula 02 — Introdução à Programação em Java

Esta aula reúne os primeiros conceitos da linguagem Java, abordando entrada e saída de dados, declaração de variáveis, estruturas condicionais, estruturas de repetição, vetores e métodos.

O código foi desenvolvido com o objetivo de praticar os fundamentos da programação e compreender a estrutura básica de uma aplicação Java.

## 📚 Conteúdos abordados

### 1. Entrada e saída de dados

Foi utilizada a classe `Scanner` para receber informações digitadas pelo usuário através do teclado.

```java
Scanner entrada = new Scanner(System.in);

nome = entrada.nextLine();
idade = entrada.nextInt();
```

- `Scanner`: permite receber dados de entrada.
- `System.in`: representa a entrada padrão do sistema.
- `nextLine()`: lê uma linha de texto.
- `nextInt()`: lê um número inteiro.

Para exibir informações no console, foi utilizado `System.out.println()`.

### 2. Declaração de variáveis

Foram utilizadas variáveis de diferentes tipos para armazenar informações:

```java
String nome;
int idade;
int contador;
```

- `String`: armazena textos.
- `int`: armazena números inteiros.

As variáveis são utilizadas para armazenar e manipular os dados durante a execução do programa.

### 3. Estrutura condicional — if e else

Foi implementada uma condição para verificar se a idade informada é maior ou igual a 18 anos.

```java
if (idade >= 18)
    System.out.println("Maior de idade");
else
    System.out.println("Menor de idade");
```

O `if` executa um bloco quando a condição é verdadeira, enquanto o `else` executa quando ela é falsa.

### 4. Estruturas de repetição

Foram estudadas três estruturas de repetição: `do-while`, `while` e `for`.

**Do-while**

```java
contador = 0;

do {
    System.out.println("estou dentro do do-while");
    contador++;
} while (contador < 10);
```

Executa o bloco de código pelo menos uma vez, verificando a condição somente depois da execução.

**While**

```java
int contador1 = 0;

while (contador1 < 10) {
    System.out.println("estou dentro do while");
    contador1++;
}
```

Verifica a condição antes de executar o bloco. A repetição continua enquanto a condição for verdadeira.

**For**

```java
for (int contador2 = 0; contador2 < 10; contador2++) {
    System.out.println("estou dentro do for");
}
```

Utiliza três partes:
- Inicialização: define o valor inicial do contador.
- Condição: determina quando a repetição deve continuar.
- Incremento: atualiza o contador a cada execução.

### 5. Vetores (Arrays)

Foram utilizados vetores para armazenar conjuntos de valores inteiros.

**Inicialização direta:**

```java
int[] vetor = {1, 2, 3};
```

**Inicialização com tamanho definido:**

```java
int[] vetor2 = new int[3];
```

Também foi demonstrada a atribuição de valores em posições específicas:

```java
vetor2[1] = 10;
```

Em Java, os índices dos vetores começam em zero. Portanto, a posição `1` representa o segundo elemento.

**Criação de vetor com tamanho informado pelo usuário:**

```java
int posicoes;
int[] teste;

posicoes = entrada.nextInt();

teste = new int[posicoes];
```

Nesse caso, o tamanho do vetor é definido durante a execução do programa, de acordo com o número informado pelo usuário.

### 6. For-each

Foi utilizada a estrutura `for-each` para percorrer os elementos dos vetores:

```java
for (int i : vetor) {
    System.out.println("vetor " + i);
}
```

O `for-each` percorre automaticamente os elementos de um array, sem precisar controlar manualmente os índices.

No código, essa estrutura foi aplicada aos três vetores: `vetor`, `vetor2` e `teste`.

### 7. Métodos e retorno de valores

Foi criado o método `soma()`, responsável por receber dois números inteiros, exibir os valores recebidos e retornar o resultado da soma.

```java
public static int soma(int numero1, int numero2) {
    System.out.println("Numero 1 " + numero1);
    System.out.println("Numero 2 " + numero2);

    return numero1 + numero2;
}
```

**Características do método:**

- `public`: permite o acesso ao método a partir de outras classes.
- `static`: permite chamar o método sem criar um objeto da classe.
- `int`: indica que o método retorna um número inteiro.
- `soma`: nome do método.
- `numero1` e `numero2`: parâmetros recebidos pelo método.
- `return`: devolve o resultado da operação.

**Chamada do método:**

```java
int resposta = soma(3, 5);

System.out.println("A resposta da soma e: " + resposta);
```

O resultado retornado pelo método é armazenado na variável `resposta`.

### 8. Encerramento do Scanner

Ao final da execução, foi utilizado:

```java
entrada.close();
```

Esse comando encerra o objeto `Scanner`, liberando o recurso utilizado para a leitura de dados.

---

## 🛠️ Tecnologias e recursos utilizados

- **Linguagem:** Java
- **Biblioteca:** `java.util.Scanner`
- **Conceitos:** variáveis, entrada e saída de dados, condicionais, laços de repetição, vetores e métodos.

## 📌 Objetivo da aula

Compreender a estrutura básica de um programa Java e praticar os principais recursos da linguagem por meio de exemplos e implementações simples.