# Aula 06 — Sobrecarga e Sobrescrita

## Organização dos Arquivos

O projeto está localizado no pacote `aula06_sobrecarga_sobrescrita.atividade6_5` e possui cinco arquivos Java:

- `Cliente.java`
- `ClienteEspecial.java`
- `Funcionario.java`
- `Item.java`
- `Main.java`

---

## 1. Cliente.java

A classe `Cliente` representa um cliente comum e contém seus dados pessoais e seu carrinho de compras.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `nome` | `String` | Nome do cliente. |
| `idade` | `int` | Idade do cliente. |
| `cpf` | `String` | CPF do cliente. |
| `endereco` | `String` | Endereço do cliente. |
| `bomCliente` | `boolean` | Indica se o cliente é considerado um bom cliente. |
| `carrinhoDeCompras` | `Item[]` | Vetor que armazena os produtos adicionados ao carrinho, com capacidade para 100 itens. |

### Construtor

`Cliente(String nome, int idade, String cpf, String endereco, boolean bomCliente)`

Inicializa os dados pessoais do cliente e cria um vetor de 100 posições para armazenar os produtos do carrinho.

### Getters e Setters

A classe possui métodos getters e setters para todos os atributos, permitindo consultar e modificar seus valores.

- `getNome()` e `setNome()`
- `getIdade()` e `setIdade()`
- `getCpf()` e `setCpf()`
- `getEndereco()` e `setEndereco()`
- `isBomCliente()` e `setBomCliente()`
- `getCarrinhoDeCompras()` e `setCarrinhoDeCompras()`

### Métodos

**`Adicionar(Item item)`**

Percorre o vetor do carrinho procurando a primeira posição disponível (`null`). Quando encontra, adiciona o produto e exibe uma mensagem de confirmação. Caso não exista espaço, informa que o carrinho está cheio.

**`Cancelar(int codigo)`**

Percorre o carrinho procurando um produto pelo seu código. Quando encontra, remove o item atribuindo `null` à posição correspondente. Caso não encontre, exibe uma mensagem informando que o produto não foi localizado.

**`Comprar()`**

Realiza o cálculo da compra dos produtos presentes no carrinho.

- Soma o valor de todos os produtos.
- Conta a quantidade de itens.
- Diminui uma unidade do estoque de cada produto comprado.
- Calcula a média de preço por item.
- Exibe o total da compra e a média.

Retorna um vetor `double[]` contendo dois valores: o total da compra e a média por item.

---

## 2. ClienteEspecial.java

A classe `ClienteEspecial` herda da classe `Cliente` por meio de `extends Cliente`. Além dos atributos e métodos herdados, possui um sistema próprio de pontos e saldo de compras.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `pontos` | `int` | Quantidade de pontos acumulados pelo cliente. |
| `saldoDeCompras` | `double` | Valor acumulado das compras utilizado para calcular novos pontos. |

### Construtor

`ClienteEspecial(String nome, int idade, String cpf, String endereco, boolean bomCliente, int pontos, double saldoDeCompras)`

Utiliza `super()` para chamar o construtor da classe `Cliente`, inicializando os atributos herdados. Em seguida, inicializa os atributos próprios da classe.

### Getters e Setters

- `getPontos()` e `setPontos()`
- `getSaldoDeCompras()` e `setSaldoDeCompras()`

Permitem consultar e modificar a quantidade de pontos e o saldo de compras.

### Métodos

**`Comprar()` — Sobrescrita**

Utiliza `@Override` para sobrescrever o método `Comprar()` da classe `Cliente`.

Sua implementação realiza os seguintes procedimentos:

- Soma os valores dos produtos presentes no carrinho.
- Conta a quantidade de itens.
- Atualiza o estoque dos produtos.
- Calcula um desconto de 5% sobre o valor total.
- Subtrai o desconto para obter o valor final da compra.
- Acrescenta o valor da compra ao `saldoDeCompras`.
- Converte o saldo acumulado em pontos: a cada R$ 100, são adicionados 5 pontos.
- Calcula a média por item considerando o valor com desconto.
- Exibe os valores da compra, o desconto, os pontos e o saldo restante.

Retorna um vetor `double[]` contendo o total com desconto e a média por item.

**`Comprar(Item item, int pontosNecessarios)` — Sobrecarga**

Permite comprar um produto específico utilizando pontos acumulados.

- Verifica se o cliente possui pontos suficientes.
- Subtrai os pontos utilizados.
- Diminui uma unidade do estoque do produto.
- Exibe os dados da compra e os pontos restantes.

Caso o cliente não tenha pontos suficientes, exibe uma mensagem informando que a compra não pode ser realizada.

---

## 3. Funcionario.java

A classe `Funcionario` herda de `ClienteEspecial`, utilizando `extends ClienteEspecial`.

Dessa forma, possui os atributos e métodos herdados de `ClienteEspecial` e `Cliente`, além de informações e funcionalidades próprias de um funcionário.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `setor` | `String` | Setor em que o funcionário trabalha. |
| `id` | `int` | Identificador do funcionário. |
| `salario` | `double` | Salário do funcionário. |

### Construtor

`Funcionario(String nome, int idade, String cpf, String endereco, boolean bomCliente, int pontos, double saldoDeCompras, String setor, int id, double salario)`

Utiliza `super()` para chamar o construtor de `ClienteEspecial`, inicializando os dados herdados. Depois, inicializa os atributos específicos do funcionário.

### Getters e Setters

- `getSetor()` e `setSetor()`
- `getId()` e `setId()`
- `getSalario()` e `setSalario()`

Permitem consultar e modificar os dados do funcionário.

### Métodos

**`RenovarEstoque(Item item, int quantidade)`**

Recebe um produto e uma quantidade a ser adicionada ao estoque.

Obtém a quantidade atual, soma a quantidade informada e atualiza o estoque do produto. Depois, exibe uma mensagem de confirmação e o novo estoque.

**`BloquearItem(Item item)`**

Altera a disponibilidade de um produto utilizando o operador lógico `!`.

Se o produto estiver disponível, passa a ficar indisponível. Se estiver indisponível, passa a ficar disponível.

Exibe uma mensagem informando a alteração e o estado atual do produto.

---

## 4. Item.java

A classe `Item` representa os produtos que podem ser armazenados no carrinho e comercializados pelo sistema.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `nome` | `String` | Nome do produto. |
| `codigo` | `int` | Código identificador do produto. |
| `valor` | `double` | Preço do produto. |
| `quantidadeEstoque` | `int` | Quantidade disponível no estoque. |
| `disponibilidade` | `boolean` | Indica se o produto está disponível. |

### Construtor

`Item(String nome, int codigo, double valor, int quantidadeEstoque, boolean disponibilidade)`

Recebe os dados do produto e inicializa todos os seus atributos.

### Getters e Setters

A classe possui métodos para consultar e modificar todos os atributos:

- `getNome()` e `setNome()`
- `getCodigo()` e `setCodigo()`
- `getValor()` e `setValor()`
- `getQuantidadeEstoque()` e `setQuantidadeEstoque()`
- `isDisponibilidade()` e `setDisponibilidade()`

Esses métodos permitem que outras classes consultem ou atualizem as informações dos produtos.

---

## 5. Main.java

A classe `Main` contém o método `main()`, responsável por executar o programa e testar as funcionalidades das demais classes.

### Método principal

**`public static void main(String[] args)`**

Dentro do método principal, são realizadas as seguintes operações:

**1. Criação dos produtos**

São instanciados três objetos da classe `Item`:

- Notebook: código 1, valor de R$ 3.000,00 e estoque de 10 unidades.
- Mouse: código 2, valor de R$ 100,00 e estoque de 20 unidades.
- Teclado: código 3, valor de R$ 200,00 e estoque de 15 unidades.

**2. Teste do Cliente**

É criado um objeto da classe `Cliente`, chamado João.

Os três produtos são adicionados ao seu carrinho por meio do método `Adicionar()`. Em seguida, o método `Comprar()` é chamado para realizar a compra e apresentar os cálculos.

**3. Teste do ClienteEspecial**

É criado um objeto da classe `ClienteEspecial`, chamado Maria, com 10 pontos iniciais e saldo de compras igual a zero.

Dois produtos são adicionados ao carrinho e o método `Comprar()` é executado, testando a sobrescrita do método, o desconto de 5% e o acúmulo de pontos.

**4. Compra utilizando pontos**

O método sobrecarregado `Comprar(Item item, int pontosNecessarios)` é chamado para realizar a compra do teclado utilizando 5 pontos.

**5. Teste do Funcionario**

É criado um objeto da classe `Funcionario`, chamado Carlos, pertencente ao setor de Estoque.

São executados dois métodos:

- `RenovarEstoque(item1, 5)`: adiciona 5 unidades ao estoque do notebook.
- `BloquearItem(item1)`: altera a disponibilidade do notebook.

---

## Relação entre as Classes

A hierarquia de herança utilizada no código é:

```text
Cliente
   |
   v
ClienteEspecial
   |
   v
Funcionario
```

A classe `Item` é utilizada pelas demais classes para representar os produtos manipulados no sistema.

A classe `Main` realiza a instanciação dos objetos e a execução dos métodos implementados.