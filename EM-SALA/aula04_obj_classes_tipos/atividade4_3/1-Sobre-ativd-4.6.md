# Atividade 4.3 — Sistema de Carrinho de Compras em Java

Esta atividade consiste na implementação de um sistema de carrinho de compras utilizando Programação Orientada a Objetos (POO) em Java. O projeto possui duas classes principais: `Cliente` e `Produto`.

A classe `Produto` representa os itens disponíveis para compra, enquanto a classe `Cliente` armazena as informações do consumidor e controla seu carrinho de compras.

## 📚 Conteúdos abordados

### 1. Organização do projeto

As duas classes pertencem ao pacote:

```java
package aula04_obj_classes_tipos.atividade4_3;
```

Estrutura do projeto:

| Classe | Responsabilidade |
|---|---|
| `Cliente` | Armazena os dados do cliente e gerencia o carrinho de compras. |
| `Produto` | Armazena as informações de cada produto. |

### 2. Classe Produto

A classe `Produto` representa um item que pode ser adicionado ao carrinho de compras.

#### 2.1. Atributos

```java
private String nome;
private boolean disponibilidade;
private String descricao;
private double valor;
```

Cada atributo armazena uma característica do produto:

- `nome`: nome do produto.
- `disponibilidade`: indica se o produto está disponível.
- `descricao`: apresenta informações adicionais sobre o produto.
- `valor`: armazena o preço do produto.

Os atributos são declarados como `private`, impedindo o acesso direto a eles por outras classes.

#### 2.2. Getters e Setters

Os métodos getters e setters permitem consultar e modificar os atributos privados.

Exemplo:

```java
public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}
```

- `getNome()`: retorna o nome do produto.
- `setNome()`: modifica o nome do produto.

O mesmo padrão é aplicado aos outros atributos.

Para o atributo booleano `disponibilidade`, é utilizado o método `isDisponibilidade()`:

```java
public boolean isDisponibilidade() {
    return disponibilidade;
}

public void setDisponibilidade(boolean disponibilidade) {
    this.disponibilidade = disponibilidade;
}
```

O prefixo `is` é uma convenção comum para métodos getters de atributos booleanos.

#### 2.3. Construtor

O construtor inicializa um objeto `Produto` no momento de sua criação.

```java
public Produto(
    String nome,
    boolean disponibilidade,
    String descricao,
    double valor
) {
    this.nome = nome;
    this.disponibilidade = disponibilidade;
    this.descricao = descricao;
    this.valor = valor;
}
```

Ele recebe quatro parâmetros e atribui cada valor ao seu respectivo atributo.

Exemplo de criação:

```java
Produto produto = new Produto(
    "Notebook",
    true,
    "Notebook para estudos",
    2500.00
);
```

Nesse exemplo, é criado um produto chamado Notebook, marcado como disponível, com sua descrição e seu preço.

### 3. Classe Cliente

A classe `Cliente` representa o consumidor que realiza as compras.

Ela armazena as informações do cliente e possui métodos responsáveis por gerenciar os produtos adicionados ao carrinho.

#### 3.1. Atributos

```java
private String nome;
private boolean vip;
private Produto[] carrinho;
```

Cada atributo possui uma função:

- `nome`: armazena o nome do cliente.
- `vip`: indica se o cliente possui categoria VIP.
- `carrinho`: vetor que armazena os produtos adicionados pelo cliente.

**Entendendo o vetor de objetos:**

```java
private Produto[] carrinho;
```

Esse atributo é um vetor de objetos da classe `Produto`.

Isso significa que o carrinho pode armazenar referências para diferentes produtos, permitindo que um cliente tenha vários itens em sua compra.

#### 3.2. Getters e Setters

Assim como na classe `Produto`, os atributos da classe `Cliente` são privados e possuem métodos para consulta e alteração.

Exemplo:

```java
public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}
```

Para o atributo booleano `vip`, temos:

```java
public boolean isVip() {
    return vip;
}

public void setVip(boolean vip) {
    this.vip = vip;
}
```

E para o carrinho:

```java
public Produto[] getCarrinho() {
    return carrinho;
}

public void setCarrinho(Produto[] carrinho) {
    this.carrinho = carrinho;
}
```

O método `getCarrinho()` retorna o vetor de produtos, enquanto `setCarrinho()` permite substituir o vetor armazenado no objeto.

#### 3.3. Construtor

O construtor da classe `Cliente` recebe o nome e a condição VIP do consumidor.

```java
public Cliente(String nome, boolean vip) {
    this.nome = nome;
    this.vip = vip;
    this.carrinho = new Produto[10];
}
```

Nesse construtor:

- O nome recebido é armazenado no atributo `nome`.
- A condição VIP é armazenada no atributo `vip`.
- Um vetor de produtos com 10 posições é criado para o carrinho.

Inicialmente, todas as posições do vetor possuem o valor `null`, pois nenhum produto foi adicionado.

### 4. Método adicionarProduto()

Esse método permite adicionar um produto ao carrinho do cliente.

```java
public void adicionarProduto(Produto produto) {

    for (int i = 0; i < carrinho.length; i++) {
        if (carrinho[i] == null) {
            carrinho[i] = produto;
            System.out.println("Produto adicionado ao carrinho.");
            return;
        }
    }

    System.out.println(
        "Não é possível adicionar mais produtos. O carrinho está cheio."
    );
}
```

O método recebe um objeto `Produto` como parâmetro e procura uma posição vazia no vetor.

**Funcionamento passo a passo:**

1. O `for` percorre todas as posições do carrinho.
2. A condição `carrinho[i] == null` verifica se a posição está vazia.
3. Quando encontra uma posição disponível, o produto é armazenado nela.
4. Uma mensagem confirma que o produto foi adicionado.
5. O `return` encerra o método para evitar que ele continue procurando outras posições.
6. Se nenhuma posição estiver vazia, uma mensagem informa que o carrinho está cheio.

**Exemplo:**

```java
cliente.adicionarProduto(produto);
```

Considerando um carrinho inicialmente vazio, o produto será armazenado na primeira posição disponível, que será a posição `0`.

### 5. Método removerProduto()

Esse método permite remover um produto do carrinho a partir de sua posição no vetor.

```java
public void removerProduto(int posicao) {

    if (posicao < 0 || posicao >= carrinho.length) {
        System.out.println("Posição inválida.");
        return;
    }

    if (carrinho[posicao] == null) {
        System.out.println("Não existe produto nessa posição.");
        return;
    }

    for (int i = posicao; i < carrinho.length - 1; i++) {
        carrinho[i] = carrinho[i + 1];
    }

    carrinho[carrinho.length - 1] = null;

    System.out.println("Produto removido do carrinho.");
}
```

O método recebe um número inteiro que representa a posição do produto que será removido.

**Funcionamento passo a passo:**

1. **Verifica se a posição é válida:** impede que o programa tente acessar uma posição fora dos limites do vetor.
2. **Verifica se existe um produto:** se a posição estiver vazia (`null`), a remoção não acontece.
3. **Desloca os produtos:** o `for` percorre as posições seguintes e copia cada produto para a posição anterior.
4. **Limpa a última posição:** atribui `null` à última posição do vetor.
5. **Exibe uma mensagem:** informa que o produto foi removido.

#### 5.1. Entendendo o deslocamento

A parte mais importante desse método é:

```java
for (int i = posicao; i < carrinho.length - 1; i++) {
    carrinho[i] = carrinho[i + 1];
}
```

Quando um produto é removido, os elementos que estão depois dele são deslocados uma posição para a esquerda.

Exemplo: considere o carrinho com três produtos:

| Posição | Produto |
|---:|---|
| 0 | Notebook |
| 1 | Mouse |
| 2 | Teclado |

Se o produto da posição `1` (Mouse) for removido, o Teclado ocupará sua posição.

Antes da remoção:

```text
[Notebook] [Mouse] [Teclado] [null]
```

Depois do deslocamento:

```text
[Notebook] [Teclado] [Teclado] [null]
```

Por fim, a última posição é definida como `null`:

```text
[Notebook] [Teclado] [null] [null]
```

Assim, o carrinho permanece organizado, sem deixar espaços vazios entre os produtos que foram mantidos.

**Por que utilizar `carrinho.length - 1`?**

O atributo `length` retorna o tamanho do vetor. Como os índices começam em zero, a última posição é sempre `length - 1`.

### 6. Método comprar()

Esse método calcula o valor total dos produtos presentes no carrinho e aplica um desconto caso o cliente seja VIP.

```java
public void comprar() {
    double total = 0;

    for (int i = 0; i < carrinho.length; i++) {
        if (carrinho[i] != null) {
            total += carrinho[i].getValor();
        }
    }

    if (vip) {
        total = total * 0.90;
    }

    System.out.println("===== CONTA =====");
    System.out.println("Cliente: " + nome);

    if (vip) {
        System.out.println("Cliente VIP: 10% de desconto.");
    }

    System.out.println("Total da compra: R$ " + total);

    for (int i = 0; i < carrinho.length; i++) {
        carrinho[i] = null;
    }
}
```

**Funcionamento passo a passo:**

1. **Inicializa o total:** cria uma variável `double total` com valor inicial igual a zero.
2. **Percorre o carrinho:** utiliza um `for` para verificar todas as posições.
3. **Ignora posições vazias:** a condição `carrinho[i] != null` garante que somente produtos existentes sejam considerados.
4. **Soma os valores:** utiliza `getValor()` para acessar o preço de cada produto.
5. **Verifica se o cliente é VIP:** se `vip` for verdadeiro, aplica um desconto de 10%.
6. **Exibe a conta:** apresenta o nome do cliente, informa o desconto quando aplicável e mostra o valor final.
7. **Limpa o carrinho:** percorre novamente o vetor e atribui `null` a todas as posições.

#### 6.1. Como funciona o cálculo do desconto?

A expressão utilizada é:

```java
total = total * 0.90;
```

O número `0.90` representa 90% do valor original.

Isso significa que o cliente paga 90% do total, recebendo 10% de desconto.

Exemplo:

| Descrição | Valor |
|---|---:|
| Notebook | R$ 2.500,00 |
| Mouse | R$ 100,00 |
| Teclado | R$ 200,00 |
| Total sem desconto | R$ 2.800,00 |
| Desconto VIP (10%) | R$ 280,00 |
| Total com desconto | R$ 2.520,00 |

Se o cliente não for VIP, o valor permanece sem alteração.

#### 6.2. Por que o carrinho é limpo depois da compra?

O trecho abaixo é responsável por esvaziar o carrinho:

```java
for (int i = 0; i < carrinho.length; i++) {
    carrinho[i] = null;
}
```

Depois que a compra é finalizada, todas as posições recebem `null`.

Isso permite que o cliente comece uma nova compra sem os produtos da compra anterior.

### 7. Relação entre as classes

As classes `Cliente` e `Produto` trabalham juntas por meio de uma associação.

A classe `Cliente` possui um atributo do tipo `Produto[]`, ou seja, um vetor capaz de armazenar vários objetos da classe `Produto`.

Representação:

```text
             Cliente
                |
                | possui
                v
          Produto[] carrinho
                |
       ---------------------
       |         |         |
       v         v         v
    Produto   Produto   Produto
```

Na prática:

- Um cliente pode possuir vários produtos no carrinho.
- Cada produto possui suas próprias informações, como nome, descrição, disponibilidade e valor.
- O cliente utiliza os métodos da classe `Produto` para consultar informações dos itens, como o preço por meio de `getValor()`.

### 8. Fluxo de funcionamento do sistema

O funcionamento geral da atividade pode ser resumido nas seguintes etapas:

```text
1. Criar os produtos
        |
        v
2. Criar o cliente
        |
        v
3. Inicializar o carrinho
        |
        v
4. Adicionar produtos
        |
        v
5. Remover produtos, se necessário
        |
        v
6. Calcular o valor total
        |
        v
7. Verificar se o cliente é VIP
        |
        v
8. Aplicar desconto, se necessário
        |
        v
9. Exibir o valor da compra
        |
        v
10. Limpar o carrinho
```

### 9. Conceitos de POO utilizados na atividade

| Conceito | Aplicação no projeto |
|---|---|
| Classes | `Cliente` e `Produto` definem as estruturas dos objetos. |
| Objetos | Representam clientes e produtos criados a partir das classes. |
| Atributos | Armazenam nome, condição VIP, descrição, disponibilidade e valor. |
| Métodos | Executam ações como adicionar, remover e comprar produtos. |
| Construtores | Inicializam os objetos e seus atributos. |
| Encapsulamento | Os atributos são privados e acessados por getters e setters. |
| Vetores de objetos | O carrinho armazena referências para objetos `Produto`. |
| Condicionais | Verificam posições disponíveis, produtos existentes e condição VIP. |
| Estruturas de repetição | Percorrem o carrinho para adicionar, remover, somar e limpar produtos. |
| Associação entre classes | A classe `Cliente` possui um vetor de objetos `Produto`. |