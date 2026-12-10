# Aula 07 — ArrayList e HashMap em Java

Esta aula aborda duas estruturas de dados importantes da linguagem Java: **ArrayList** e **HashMap**. Ambas fazem parte do pacote `java.util` e permitem armazenar e organizar conjuntos de informações de maneiras diferentes.

O conteúdo apresenta as diferenças entre arrays tradicionais e listas dinâmicas, os principais métodos utilizados para manipular coleções e o armazenamento de informações por meio de pares de chave e valor.

O objetivo é compreender como utilizar essas estruturas para armazenar, consultar, alterar, remover e percorrer dados durante a execução de um programa.

## 📚 Conteúdos abordados

### 1. Revisão de arrays tradicionais

Inicialmente, foi apresentada uma revisão sobre os arrays tradicionais, utilizados para armazenar vários elementos do mesmo tipo.

**Exemplo:**

```java
String[] alunos = new String[3];

alunos[0] = "Ana";
alunos[1] = "Bruno";
alunos[2] = "Carlos";
```

Nesse exemplo, foi criado um array de textos com três posições.

Uma limitação dos arrays tradicionais é que seu tamanho é definido no momento da criação. Caso seja necessário adicionar novos elementos além da capacidade inicial, será necessário criar outro array e copiar os dados.

Essa limitação introduz a necessidade de utilizar estruturas com tamanho dinâmico, como o `ArrayList`.

### 2. ArrayList

O `ArrayList` é uma estrutura semelhante a um array, mas possui tamanho dinâmico, permitindo adicionar e remover elementos durante a execução do programa.

Ele faz parte do pacote `java.util`.

**Importação:**

```java
import java.util.ArrayList;
```

**Criação de uma lista de textos:**

```java
ArrayList<String> alunos = new ArrayList<>();
```

Também é possível utilizar a inferência de tipo local com `var`:

```java
var alunos = new ArrayList<String>();
```

Nesse caso, o Java identifica automaticamente o tipo da variável a partir da expressão utilizada na inicialização.

**Características do ArrayList:**

- Permite adicionar novos elementos sem definir previamente um limite fixo de posições.
- Permite remover elementos da lista.
- Possibilita acessar os elementos por meio de índices.
- Ajusta automaticamente sua capacidade interna conforme a necessidade.

### 3. Funcionamento interno do ArrayList

Foi apresentado como o `ArrayList` organiza seus elementos internamente utilizando um array.

Embora a lista possua tamanho dinâmico, internamente ela utiliza um array tradicional para armazenar as referências dos objetos.

É importante compreender duas características:

- **Tamanho (`size`):** representa a quantidade de elementos efetivamente armazenados.
- **Capacidade (`capacity`):** representa a quantidade de posições disponíveis no array interno.

Quando a capacidade interna é atingida, o Java realiza um processo chamado `Resize`, responsável por aumentar o espaço disponível.

**Processo de redimensionamento:**

1. O método `add()` identifica que não existem mais posições disponíveis.
2. Uma nova capacidade é calculada.
3. Um novo array interno é criado.
4. Os elementos anteriores são copiados para o novo array.
5. O novo elemento é inserido.
6. O array antigo deixa de ser utilizado e poderá ser removido pelo Garbage Collector.

Na implementação apresentada no material, o crescimento da capacidade ocorre em aproximadamente 50%.

**ArrayList sem tamanho definido:**

```java
ArrayList<String> alunos = new ArrayList<>();
```

Quando uma lista é criada sem capacidade inicial definida, o Java utiliza uma estratégia de alocação tardia (`Lazy Initialization`).

Isso significa que o espaço interno para armazenar os elementos é alocado quando ocorre a primeira inserção.

Na implementação apresentada, a capacidade inicial padrão é de 10 posições.

### 4. Métodos add() e get()

Foram apresentados dois métodos fundamentais para trabalhar com listas: `add()` e `get()`.

**Método add():**

Adiciona um novo elemento ao final da lista.

```java
ArrayList<String> alunos = new ArrayList<>();

alunos.add("Ana");
alunos.add("Bruno");
alunos.add("Carlos");

System.out.println(alunos);
```

**Saída:**

```text
[Ana, Bruno, Carlos]
```

**Método get():**

Permite recuperar um elemento utilizando seu índice.

```java
System.out.println(alunos.get(0));
System.out.println(alunos.get(1));
```

**Saída:**

```text
Ana
Bruno
```

Assim como nos arrays tradicionais, os índices do `ArrayList` começam em zero.

### 5. Métodos set(), remove() e size()

Também foram estudados métodos utilizados para modificar e consultar a quantidade de elementos da lista.

**Método set():**

Permite substituir um elemento em uma posição específica.

```java
alunos.set(1, "Beatriz");

System.out.println(alunos);
```

**Resultado:**

```text
[Ana, Beatriz, Carlos]
```

Nesse exemplo, o elemento da posição `1`, que anteriormente era Bruno, foi substituído por Beatriz.

**Método remove():**

Permite remover elementos da lista de duas maneiras:

Removendo pelo índice:

```java
alunos.remove(0);
```

Removendo pelo próprio valor:

```java
alunos.remove("Carlos");
```

**Método size():**

Retorna a quantidade de elementos existentes na lista.

```java
System.out.println("Quantidade de alunos: " + alunos.size());
```

Diferentemente da capacidade interna, o `size()` considera apenas os elementos efetivamente armazenados.

### 6. Percorrendo um ArrayList

Foram apresentadas duas maneiras de percorrer os elementos de uma lista: utilizando o `for` tradicional e o `for-each`.

**For tradicional:**

```java
for (int i = 0; i < alunos.size(); i++) {
    System.out.println(alunos.get(i));
}
```

Nesse caso, é necessário utilizar um contador para acessar cada elemento por meio do seu índice.

**For-each:**

```java
for (String aluno : alunos) {
    System.out.println(aluno);
}
```

O `for-each` percorre automaticamente todos os elementos da lista, sem precisar controlar os índices manualmente.

### 7. Outros métodos importantes do ArrayList

Além dos métodos apresentados anteriormente, existem outras operações importantes para manipular listas.

| Método | Função |
|---|---|
| `add()` | Adiciona um elemento à lista. |
| `get()` | Recupera um elemento pelo índice. |
| `set()` | Altera um elemento em determinada posição. |
| `remove()` | Remove um elemento da lista. |
| `size()` | Retorna a quantidade de elementos. |
| `contains()` | Verifica se a lista contém determinado valor. |
| `isEmpty()` | Verifica se a lista está vazia. |
| `clear()` | Remove todos os elementos da lista. |

Esses métodos facilitam o gerenciamento das informações armazenadas, permitindo realizar diferentes operações sem precisar manipular diretamente um array.

### 8. ArrayList com tipos primitivos

O Java não permite utilizar tipos primitivos diretamente como parâmetros genéricos de um `ArrayList`.

Portanto, a seguinte declaração não é válida:

```java
ArrayList<int> numeros;
```

Para trabalhar com números inteiros, é necessário utilizar a classe wrapper correspondente: `Integer`.

**Exemplo:**

```java
ArrayList<Integer> numeros = new ArrayList<>();

numeros.add(10);
numeros.add(20);
numeros.add(30);

for (Integer numero : numeros) {
    System.out.println(numero);
}
```

As classes wrapper representam tipos primitivos por meio de objetos.

Algumas correspondências importantes são:

| Tipo primitivo | Classe wrapper |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `float` | `Float` |
| `char` | `Character` |
| `boolean` | `Boolean` |
| `long` | `Long` |

O Java também realiza conversões automáticas entre tipos primitivos e suas respectivas classes wrapper, por meio de `Autoboxing` e `Unboxing`.

### 9. HashMap

O `HashMap` é uma estrutura de dados utilizada para armazenar informações no formato de pares de chave e valor.

Diferentemente do `ArrayList`, que organiza seus elementos por índices, o `HashMap` permite localizar informações diretamente por meio de uma chave.

**Exemplo apresentado na aula:**

```text
2024001 → Ana
2024002 → Bruno
2024003 → Carlos
```

Nesse exemplo, cada matrícula funciona como uma chave para identificar o aluno correspondente.

**Importação:**

```java
import java.util.HashMap;
```

**Criação:**

```java
HashMap<Integer, String> alunos = new HashMap<>();
```

Nessa declaração:

- `HashMap`: estrutura utilizada para armazenar pares de chave e valor.
- `Integer`: representa o tipo da chave.
- `String`: representa o tipo do valor.
- `alunos`: nome da variável que armazena o mapa.

Dessa maneira, a matrícula é utilizada para localizar o nome do aluno.

### 10. Métodos put() e get() do HashMap

Foram apresentados os métodos utilizados para inserir e recuperar informações de um `HashMap`.

**Método put():**

Adiciona um par de chave e valor ao mapa.

```java
HashMap<Integer, String> alunos = new HashMap<>();

alunos.put(1001, "Ana");
alunos.put(1002, "Bruno");
alunos.put(1003, "Carlos");
```

**Método get():**

Recupera o valor associado a determinada chave.

```java
System.out.println(alunos.get(1002));
```

**Saída:**

```text
Bruno
```

Nesse exemplo, o Java procura a chave `1002` e retorna o valor correspondente.

Caso a chave não exista, o método `get()` retorna `null`.

### 11. Alterando e removendo valores no HashMap

O método `put()` também pode ser utilizado para modificar um valor já existente.

Quando uma chave já cadastrada é utilizada novamente, seu valor anterior é substituído.

**Exemplo:**

```java
alunos.put(1002, "Beatriz");

System.out.println(alunos.get(1002));
```

**Saída:**

```text
Beatriz
```

Nesse caso, o nome Bruno foi substituído por Beatriz, pois a chave `1002` já existia no mapa.

**Método remove():**

Permite remover um elemento utilizando sua chave.

```java
alunos.remove(1002);
```

Após essa operação, o par correspondente à chave `1002` deixa de existir no `HashMap`.

### 12. Verificando a existência de chaves e valores

Foram apresentados dois métodos utilizados para verificar se determinada informação está armazenada no mapa.

**Método containsKey():**

Verifica se determinada chave existe.

```java
if (alunos.containsKey(1001)) {
    System.out.println("Matrícula encontrada.");
}
```

**Método containsValue():**

Verifica se determinado valor existe.

```java
if (alunos.containsValue("Ana")) {
    System.out.println("Aluno encontrado.");
}
```

A diferença entre os dois métodos está no tipo de informação pesquisada:

- `containsKey()`: verifica a existência de uma chave.
- `containsValue()`: verifica a existência de um valor.

### 13. Percorrendo um HashMap

Para percorrer os elementos de um `HashMap`, foi apresentado o método `keySet()`, que permite acessar o conjunto de chaves armazenadas.

**Percorrendo apenas as chaves:**

```java
for (Integer matricula : alunos.keySet()) {
    System.out.println(matricula);
}
```

Nesse exemplo, são exibidas todas as matrículas cadastradas.

**Percorrendo as chaves e seus respectivos valores:**

```java
for (Integer matricula : alunos.keySet()) {
    String nome = alunos.get(matricula);

    System.out.println(matricula + " - " + nome);
}
```

**Saída possível:**

```text
1001 - Ana
1002 - Bruno
1003 - Carlos
```

Dessa maneira, é possível utilizar cada chave para recuperar o valor correspondente e exibir as informações armazenadas.

A ordem de iteração de um `HashMap` não é garantida, portanto, os elementos podem aparecer em uma ordem diferente da sequência de inserção.

### 14. Exercícios propostos

Ao final da aula, foram apresentados exercícios para praticar os conceitos de `ArrayList` e `HashMap`.

**Exercício 1 — ArrayList básico**

Criar um `ArrayList<String>` contendo cinco nomes e exibir todos utilizando a estrutura `for-each`.

**Exercício 2 — Notas**

Criar um `ArrayList<Double>` com cinco notas, calcular a média e informar quantas notas estão acima da média.

**Exercício 3 — Cadastro de produtos**

Criar um `HashMap<String, Double>` no qual a chave seja o nome do produto e o valor seja seu preço.

O programa deve cadastrar cinco produtos e permitir consultar o preço informando o nome.

**Exercício 4 — Agenda telefônica**

Utilizar `HashMap<String, String>` para criar uma agenda no formato Nome → Telefone.

O programa deve permitir:

- Cadastrar contatos.
- Consultar contatos.
- Remover contatos.

**Exercício 5 — Sistema de alunos**

Criar uma classe `Aluno` contendo matrícula, nome e nota.

Os alunos devem ser armazenados em um `HashMap<Integer, Aluno>`, utilizando a matrícula como chave.

O sistema deve permitir:

- Cadastrar alunos.
- Procurar alunos pela matrícula.
- Listar os alunos cadastrados.
- Alterar a nota de um aluno.
- Remover um cadastro.

## 📝 Revisão da aula

Ao final, foram estudadas duas estruturas importantes para o armazenamento e gerenciamento de dados em Java:

- `ArrayList`: permite armazenar elementos em uma lista de tamanho dinâmico, utilizando índices para acessar suas posições.
- `HashMap`: permite armazenar informações em pares de chave e valor, facilitando a localização de dados por meio de identificadores.

Também foram apresentados os principais métodos de manipulação dessas estruturas, além das formas de percorrer seus elementos utilizando estruturas de repetição.

A aula demonstra como utilizar coleções em Java para desenvolver aplicações mais flexíveis, facilitando o armazenamento, a consulta, a alteração e a remoção de informações.