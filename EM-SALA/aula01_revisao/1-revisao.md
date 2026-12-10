☕ Programação — Aula 1: Revisão de Java


📑 Índice

1. Tipos de Dados em Java
2. Entrada de Dados (Inputs)
3. Estruturas de Controle
4. Vetores e Matrizes
5. Procedimentos e Funções
6. Recursão
7. Exercícios de Fixação

1. Tipos de Dados em Java


🔹 Tipos Primitivos

Armazenam o valor diretamente na memória:

Tipo	Tamanho	Descrição	Intervalo de Valores
byte
	8 bits	Inteiro	\(-128\) a \(127\)
short
	16 bits	Inteiro	\(-32.768\) a \(32.767\)
int
	32 bits	Inteiro	\(-2^{31}\) a \(2^{31}-1\) (aprox. \(\pm 2\) bilhões)
long
	64 bits	Inteiro	\(-2^{63}\) a \(2^{63}-1\) (números muito grandes)
float
	32 bits	Ponto flutuante	Aprox. \(\pm 3,40282347 \times 10^{38}\) (6–7 dígitos decimais)
double
	64 bits	Ponto flutuante	Aprox. \(\pm 1,7976931348623157 \times 10^{308}\) (15 dígitos decimais)
char
	16 bits	Caractere Unicode	'\u0000' (0) a '\uffff' (65.535)
boolean
	1 bit*	Lógico	true (verdadeiro) ou false (falso)


🔹 Tipos Derivados (Reference Types)

Não armazenam o valor diretamente, mas sim um endereço de memória (referência) para o objeto:
• Classes: Qualquer classe definida pelo programador ou da API Java (ex: Scanner, Integer, objetos customizados).
• Interfaces: Estruturas que definem contratos de métodos.
• Arrays: Coleções de tipos primitivos ou objetos (ex: int[], String[]).
• String: Classe imutável especial em Java para manipulação de textos.
• Wrapper Classes: Classes de "embrulho" (Integer, Double, Boolean, etc.) que permitem tratar tipos primitivos como objetos.

2. Entrada de Dados (Inputs)

Para ler dados digitados pelo usuário no console, utiliza-se a classe Scanner do pacote java.util:
java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);

System.out.print("Digite seu nome: ");
String nome = scanner.nextLine();

System.out.print("Digite sua idade: ");
int idade = scanner.nextInt();

System.out.println("Olá " + nome + ", você tem " + idade + " anos.");
scanner.close();
Use o código com cuidado.

3. Estruturas de Controle


🔀 Condicionais (if / else)

Permitem executar blocos de código diferentes dependendo de uma condição lógica:
java
if (condicao) {
    // seu código
} else {
    // mais código
}
Use o código com cuidado.

🔁 Laços de Repetição (while e for)

• while: Repete o bloco enquanto a condição for verdadeira.
• for: Ideal quando se conhece o número de repetições (declaração, condição e incremento).
java
while (condicao) {
    // seu código
}

for (declaracao; condicao; incremento) {
    // seu código
}
Use o código com cuidado.

4. Vetores e Matrizes


📊 Vetores (Arrays Unidimensionais)

Conjunto de itens do mesmo tipo acessados por um índice que começa em zero (0):
java
int[] array = {10, 4, 5, 7};
System.out.println(array[2]); // Resultado: 5
Use o código com cuidado.

▦ Matrizes (Arrays Multidimensionais)

Semelhantes aos vetores, porém com duas ou mais dimensões, exigindo um índice para cada dimensão:
java
int[][] array2D = new int[2][2];
System.out.println(array2D[0][1]);
Use o código com cuidado.

5. Procedimentos e Funções

Ambos evitam repetição de código permitindo executar um conjunto de instruções várias vezes, podendo ou não receber parâmetros. A diferença está no retorno:

Característica	Procedimento	Função
Retorno
	Não retorna resultado (void)	Sempre retorna um resultado (return)
Objetivo
	Executar uma ação (ex: imprimir na tela)	Calcular e devolver um valor


Exemplo de Procedimento (void)

java
public static void imprimir() {
    System.out.println("Dentro do procedimento");
    System.out.println("Tudo está funcionando");
}
Use o código com cuidado.

Exemplo de Função (com return)

java
public static int soma(int x, int y) {
    return x + y;
}
Use o código com cuidado.

6. Recursão

É a técnica em que uma função chama a si mesma dentro de seu próprio corpo.
• Vantagens: Usa linguagem matemática forte, é simples, direta e gera códigos menores.
• Desvantagem: Pode ter um alto custo computacional (uso de memória na pilha de chamadas).
• Estrutura obrigatória:
	1. Caso base: Condição de parada para evitar loop infinito.
	2. Passo de transição: Chamada recursiva que aproxima o problema do caso base.

## 💻 Exercício  de MATRIZ

Desafio proposto na aula:

- [ ] **1. Matriz Transposta:** Imprimir uma matriz de inteiros `3x3` transposta.
- [ ] **2. Menor Valor do Vetor:** Criar uma função que receba um vetor e imprima o menor valor contido nele.
- [ ] **3. Verificador de Número Primo:** Criar uma função que receba um número inteiro e retorne `true` caso seja primo e `false` caso contrário.
- [ ] **4. Primos em um Intervalo:** Criar uma função que receba dois inteiros (limite inferior e limite superior) e imprima todos os números primos dentro desse intervalo.
- [ ] **5. Fatorial (Iterativo e Recursivo):** Criar uma função que receba um número inteiro e retorne o seu fatorial, implementando tanto a abordagem iterativa quanto a recursiva.