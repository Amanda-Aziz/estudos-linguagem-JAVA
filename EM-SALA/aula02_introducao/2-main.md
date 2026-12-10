# Main — Testes da Aula 02

Classe responsável por executar e testar os conceitos implementados na classe `Introducao`, permitindo observar o funcionamento de entradas de dados, estruturas condicionais, métodos e vetores.

## 📚 Funcionalidades testadas

### 1. Entrada de dados com Scanner

Utiliza a classe `Scanner` para receber informações digitadas pelo usuário:

```java
Scanner entrada = new Scanner(System.in);

String nome = entrada.nextLine();
int idade = entrada.nextInt();
```

São solicitados o nome e a idade, que posteriormente são exibidos no console.

### 2. Estrutura condicional (if/else)

Verifica a idade informada pelo usuário para identificar se ele é maior ou menor de idade.

```java
if (idade >= 18) {
    System.out.println("Maior de idade");
} else {
    System.out.println("Menor de idade");
}
```

### 3. Chamada de método com retorno

Testa o método `soma()` da classe `Introducao`, passando dois números inteiros como argumentos.

```java
int resultado = Introducao.soma(numero1, numero2);
```

O resultado retornado pelo método é armazenado na variável `resultado` e exibido no console.

### 4. Declaração e utilização de vetores

Cria um vetor de inteiros com três elementos:

```java
int[] vetor = {10, 20, 30};
```

O vetor é utilizado para armazenar valores numéricos.

### 5. Estrutura de repetição for-each

Percorre todos os elementos do vetor e imprime seus valores:

```java
for (int numero : vetor) {
    System.out.println(numero);
}
```

Essa estrutura permite acessar os elementos do vetor sem utilizar índices manualmente.

### 6. Encerramento do Scanner

Ao finalizar os testes, o Scanner é fechado:

```java
entrada.close();
```

## 🛠️ Organização dos arquivos

O exercício está organizado em duas classes:

- **Introducao.java:** contém os conceitos e exemplos implementados durante a aula.
- **Main.java:** realiza a execução e os testes das funcionalidades da classe `Introducao`.

## 🎯 Objetivo

Praticar a utilização de métodos entre classes, passagem de parâmetros, retorno de valores, entrada de dados e manipulação de vetores, reforçando os fundamentos iniciais da programação em Java.