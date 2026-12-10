# Aula 01 — Revisão de Java

Esta aula reúne uma revisão dos principais fundamentos da linguagem Java, abordando tipos de dados, entrada de informações, estruturas condicionais, estruturas de repetição, vetores, matrizes, procedimentos, funções e recursão.

O conteúdo tem como objetivo relembrar os conceitos fundamentais da programação e praticar sua aplicação por meio de exemplos e exercícios.

## 📑 Índice

1. Tipos de dados em Java
2. Entrada de dados (Scanner)
3. Estruturas de controle
4. Vetores e matrizes
5. Procedimentos e funções
6. Recursão
7. Exercícios de fixação

## 📚 Conteúdos abordados

### 1. Tipos de dados em Java

Os tipos de dados definem quais valores podem ser armazenados em uma variável e quais operações podem ser realizadas com eles.

Em Java, são divididos em tipos primitivos e tipos de referência.

**Tipos primitivos**

Armazenam valores primitivos diretamente, sendo classificados em numéricos e lógicos.

| Tipo | Tamanho | Descrição | Intervalo de valores |
|---|---|---|---|
| `byte` | 8 bits | Inteiro | -128 a 127 |
| `short` | 16 bits | Inteiro | -32.768 a 32.767 |
| `int` | 32 bits | Inteiro | \(-2^{31}\) a \(2^{31}-1\) |
| `long` | 64 bits | Inteiro | \(-2^{63}\) a \(2^{63}-1\) |
| `float` | 32 bits | Ponto flutuante | Aproximadamente 6–7 dígitos de precisão |
| `double` | 64 bits | Ponto flutuante | Aproximadamente 15 dígitos de precisão |
| `char` | 16 bits | Caractere Unicode | `'\u0000'` a `'\uffff'` |
| `boolean` | Não especificado | Lógico | `true` ou `false` |

**Exemplo em Java:**

```java
byte idade = 20;
short quantidade = 300;
int numero = 1000;
long populacao = 1000000L;

float altura = 1.75f;
double preco = 19.99;

char letra = 'A';
boolean aprovado = true;
```

**Tipos de referência (Reference Types)**

Não armazenam diretamente o objeto, mas uma referência que permite acessá-lo.

Principais exemplos:

- **Classes:** estruturas que definem atributos e métodos, como `Scanner` e classes criadas pelo programador.
- **Interfaces:** definem contratos que podem ser implementados por classes.
- **Arrays:** armazenam conjuntos de elementos do mesmo tipo, como `int[]` e `String[]`.
- **String:** classe utilizada para representar e manipular textos.
- **Wrapper Classes:** classes que representam tipos primitivos como objetos, como `Integer`, `Double` e `Boolean`.

### 2. Entrada de dados (Scanner)

Para receber informações digitadas pelo usuário no console, foi utilizada a classe `Scanner`, pertencente ao pacote `java.util`.

**Exemplo em Java:**

```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);

System.out.print("Digite seu nome: ");
String nome = scanner.nextLine();

System.out.print("Digite sua idade: ");
int idade = scanner.nextInt();

System.out.println("Olá " + nome + ", você tem " + idade + " anos.");

scanner.close();
```

**Principais elementos:**

- `import java.util.Scanner`: importa a classe Scanner.
- `Scanner`: permite receber dados de entrada.
- `System.in`: representa a entrada padrão do sistema.
- `nextLine()`: lê uma linha de texto.
- `nextInt()`: lê um número inteiro.
- `close()`: encerra o Scanner e libera o recurso utilizado.

### 3. Estruturas de controle

As estruturas de controle permitem determinar a ordem de execução das instruções de um programa, utilizando condições e repetições.

**Condicionais — if e else**

Permitem executar diferentes blocos de código dependendo de uma condição lógica.

```java
if (condicao) {
    // Código executado se a condição for verdadeira
} else {
    // Código executado se a condição for falsa
}
```

- `if`: executa um bloco quando a condição é verdadeira.
- `else`: executa um bloco quando a condição é falsa.

**Laços de repetição — while e for**

São utilizados para repetir blocos de código enquanto determinada condição for verdadeira.

**While**

```java
while (condicao) {
    // Código a ser repetido
}
```

Verifica a condição antes de executar o bloco. A repetição continua enquanto ela for verdadeira.

**For**

```java
for (inicializacao; condicao; incremento) {
    // Código a ser repetido
}
```

Utiliza três partes:

- Inicialização: define o valor inicial do contador.
- Condição: determina quando a repetição deve continuar.
- Incremento: atualiza o contador a cada execução.

O `for` é bastante utilizado quando se conhece a quantidade de repetições.

### 4. Vetores e matrizes

Vetores e matrizes são estruturas utilizadas para armazenar conjuntos de elementos do mesmo tipo.

**Vetores (Arrays unidimensionais)**

Armazenam vários valores em uma única estrutura, sendo acessados por índices que começam em zero.

**Inicialização direta:**

```java
int[] array = {10, 4, 5, 7};

System.out.println(array[2]);
```

**Resultado:**

```text
5
```

O índice `2` representa o terceiro elemento do vetor.

**Inicialização com tamanho definido:**

```java
int[] vetor = new int[5];

vetor[0] = 10;
vetor[1] = 20;
```

Nesse caso, foi criado um vetor com cinco posições, inicialmente preenchidas com o valor padrão do tipo `int`, que é zero.

**Matrizes (Arrays multidimensionais)**

São semelhantes aos vetores, porém possuem duas ou mais dimensões, permitindo organizar os dados em linhas e colunas.

**Exemplo em Java:**

```java
int[][] matriz = new int[2][2];

matriz[0][0] = 10;
matriz[0][1] = 20;
matriz[1][0] = 30;
matriz[1][1] = 40;

System.out.println(matriz[0][1]);
```

**Resultado:**

```text
20
```

O primeiro índice representa a linha e o segundo representa a coluna.

### 5. Procedimentos e funções

Procedimentos e funções permitem organizar o código em blocos reutilizáveis, evitando a repetição de instruções.

Em Java, ambos são implementados por meio de métodos. A principal diferença apresentada está no retorno de valores.

| Característica | Procedimento | Função |
|---|---|---|
| Retorno | Não retorna resultado (`void`) | Retorna um resultado utilizando `return` |
| Objetivo | Executar uma ação | Calcular ou produzir um valor |

**Exemplo de procedimento (void)**

```java
public static void imprimir() {
    System.out.println("Dentro do procedimento");
    System.out.println("Tudo está funcionando");
}
```

O método `imprimir()` executa instruções, mas não devolve nenhum valor.

**Exemplo de função (com return)**

```java
public static int soma(int x, int y) {
    return x + y;
}
```

O método `soma()` recebe dois números inteiros e retorna o resultado da adição.

**Chamada dos métodos:**

```java
imprimir();

int resultado = soma(3, 5);

System.out.println("Resultado: " + resultado);
```

**Características dos métodos:**

- `public`: define o nível de acesso ao método.
- `static`: permite chamar o método sem criar um objeto da classe.
- `void`: indica que o método não retorna um valor.
- `int`: indica que o método retorna um número inteiro.
- `return`: devolve o resultado da função.
- Parâmetros: recebem os valores utilizados pelo método.

### 6. Recursão

A recursão é uma técnica de programação em que uma função ou método chama a si mesmo durante sua execução.

É utilizada para resolver problemas que podem ser divididos em problemas menores do mesmo tipo.

**Vantagens:**

- Pode produzir códigos menores e mais simples.
- Apresenta uma estrutura próxima de algumas definições matemáticas.
- Facilita a resolução de determinados problemas.

**Desvantagens:**

- Pode apresentar alto custo computacional.
- Utiliza memória na pilha de chamadas (*Call Stack*).
- Pode causar estouro de pilha (*Stack Overflow*) quando não existe uma condição de parada adequada.

**Estrutura obrigatória da recursão:**

1. **Caso base:** condição de parada que impede chamadas infinitas.
2. **Passo de transição:** chamada recursiva que aproxima o problema do caso base.

**Exemplo em Java — Fatorial:**

```java
public static int fatorial(int numero) {

    if (numero == 0 || numero == 1) {
        return 1;
    }

    return numero * fatorial(numero - 1);
}
```

**Chamada do método:**

```java
int resultado = fatorial(5);

System.out.println(resultado);
```

**Resultado:**

```text
120
```

Nesse exemplo, o método chama a si mesmo até atingir o caso base (`numero == 0` ou `numero == 1`).

---

## 💻 Exercícios de fixação

Desafios propostos na aula para praticar os conceitos estudados:

- [ ] **1. Matriz Transposta:** criar uma matriz de inteiros `3x3` e imprimir sua transposta, invertendo linhas e colunas.
- [ ] **2. Menor Valor do Vetor:** criar uma função que receba um vetor e imprima o menor valor contido nele.
- [ ] **3. Verificador de Número Primo:** criar uma função que receba um número inteiro e retorne `true` caso seja primo e `false` caso contrário.
- [ ] **4. Primos em um Intervalo:** criar uma função que receba dois inteiros (limite inferior e limite superior) e imprima todos os números primos dentro desse intervalo.
- [ ] **5. Fatorial (Iterativo e Recursivo):** criar uma função que receba um número inteiro e retorne seu fatorial, implementando tanto a abordagem iterativa quanto a recursiva.