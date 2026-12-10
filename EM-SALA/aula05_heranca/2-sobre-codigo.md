# Aula 5 — Herança: Sistema Bancário e Investimentos

Esta atividade prática trabalha os conceitos de **herança, reutilização de código, associação entre classes e polimorfismo** em Java. Foi desenvolvido um pequeno sistema bancário que representa clientes, funcionários, contas e investimentos, utilizando a herança para compartilhar características e implementar comportamentos específicos.

## 📚 Conteúdos abordados

### 1. Classe `Conta`

A classe `Conta` representa uma conta bancária e funciona como superclasse da classe `Investimento`.

**Atributos:**

- `agencia`: armazena o número da agência.
- `numero`: armazena o número da conta.
- `saldo`: armazena o saldo disponível.

Todos os atributos são `private`, garantindo o encapsulamento.

**Getters e setters**

Foram implementados métodos para consultar e modificar os atributos:

- `getAgencia()` e `setAgencia()`.
- `getNumero()` e `setNumero()`.
- `getSaldo()` e `setSaldo()`.

**Construtor**

O construtor recebe os dados necessários para criar uma conta:

```java
public Conta(String agencia, String numero, double saldo) {
    this.agencia = agencia;
    this.numero = numero;
    this.saldo = saldo;
}
```

**Métodos**

A classe possui dois métodos principais:

**`saque(double valor)`**

Realiza a retirada de um valor da conta, desde que ele seja positivo e não ultrapasse o saldo disponível.

```java
public void saque(double valor) {
    if (valor > 0 && valor <= saldo) {
        saldo -= valor;
    }
}
```

**`deposito(double valor)`**

Adiciona um valor ao saldo da conta, desde que o valor seja positivo.

```java
public void deposito(double valor) {
    if (valor > 0) {
        saldo += valor;
    }
}
```

Dessa forma, a classe `Conta` concentra as características e operações básicas de uma conta bancária.

### 2. Classe `Cliente`

A classe `Cliente` representa uma pessoa que possui uma conta bancária.

**Atributos:**

- `nome`: armazena o nome do cliente.
- `idade`: armazena a idade do cliente.
- `conta`: armazena uma referência a um objeto da classe `Conta`.

O atributo `conta` estabelece uma associação entre `Cliente` e `Conta`, permitindo que cada cliente tenha uma conta vinculada a ele.

**Getters e setters**

Foram implementados métodos para acessar e modificar os atributos:

- `getNome()` e `setNome()`.
- `getIdade()` e `setIdade()`.
- `getConta()` e `setConta()`.

**Construtor**

O construtor recebe o nome, a idade e a conta do cliente:

```java
public Cliente(String nome, int idade, Conta conta) {
    this.nome = nome;
    this.idade = idade;
    this.conta = conta;
}
```

Assim, ao criar um cliente, já é possível associá-lo a uma conta bancária.

### 3. Classe `Funcionario`

A classe `Funcionario` representa um funcionário do banco e utiliza herança para reaproveitar as características de `Cliente`.

```java
public class Funcionario extends Cliente {
```

Ao utilizar `extends Cliente`, a classe `Funcionario` herda os atributos e métodos acessíveis de `Cliente`, como nome, idade e conta.

**Atributo próprio:**

- `cargo`: armazena o cargo ocupado pelo funcionário.

**Getter e setter**

- `getCargo()`: retorna o cargo.
- `setCargo()`: modifica o cargo.

**Construtor**

O construtor utiliza `super()` para chamar o construtor da superclasse `Cliente`:

```java
public Funcionario(String nome, int idade, Conta conta, String cargo) {
    super(nome, idade, conta);
    this.cargo = cargo;
}
```

O `super(nome, idade, conta)` inicializa os atributos herdados. Em seguida, `this.cargo = cargo` inicializa o atributo específico de `Funcionario`.

**Método `investimentoEspecial(double valor)`**

Esse método implementa uma funcionalidade exclusiva dos funcionários: a possibilidade de receber um rendimento especial.

```java
public void investimentoEspecial(double valor) {
    Random gerador = new Random();
    int sorteio = gerador.nextInt(100);

    if (sorteio < 60) {
        double rendimento = valor * 0.50;
        getConta().setSaldo(getConta().getSaldo() + rendimento);
    }
}
```

O funcionamento ocorre da seguinte maneira:

1. É criado um objeto `Random` para gerar números aleatórios.
2. `nextInt(100)` sorteia um número entre 0 e 99.
3. Se o número sorteado for menor que 60, o funcionário recebe o rendimento.
4. O rendimento corresponde a 50% do valor informado.
5. O valor calculado é acrescentado ao saldo da conta vinculada ao funcionário.

Portanto, existe uma chance de 60% de o funcionário receber o rendimento em cada chamada do método.

O método utiliza `getConta()` para acessar a conta herdada de `Cliente` e `setSaldo()` para atualizar seu saldo.

### 4. Classe `Investimento`

A classe `Investimento` representa uma modalidade de conta que possui uma característica adicional: o nível de risco do investimento.

Ela herda da classe `Conta`:

```java
public class Investimento extends Conta {
```

Com isso, `Investimento` aproveita os atributos e métodos de `Conta`, como agência, número, saldo, saque e depósito.

**Atributo próprio:**

- `risco`: representa o nível de risco do investimento.

O atributo é do tipo `String` e pode receber três valores utilizados na implementação:

- `"baixo"`
- `"medio"`
- `"alto"`

**Getter e setter**

- `getRisco()`: retorna o nível de risco.
- `setRisco()`: modifica o nível de risco.

**Construtor**

O construtor utiliza `super()` para inicializar os atributos herdados de `Conta`:

```java
public Investimento(String agencia, String numero, double saldo, String risco) {
    super(agencia, numero, saldo);
    this.risco = risco;
}
```

Assim, a agência, o número e o saldo são inicializados pelo construtor da superclasse, enquanto o risco é definido na própria classe `Investimento`.

**Método `investir(double valor)`**

Esse método simula um investimento com rendimento baseado no nível de risco escolhido.

```java
public void investir(double valor) {
    Random gerador = new Random();
    int sorteio = gerador.nextInt(100);

    if (risco.equals("baixo")) {
        if (sorteio < 85) {
            double rendimento = valor * 0.025;
            setSaldo(getSaldo() + rendimento);
        }
    } else if (risco.equals("medio")) {
        if (sorteio < 45) {
            double rendimento = valor * 0.30;
            setSaldo(getSaldo() + rendimento);
        }
    } else if (risco.equals("alto")) {
        if (sorteio < 2) {
            double rendimento = valor * 1.00;
            setSaldo(getSaldo() + rendimento);
        }
    }
}
```

O método utiliza um sorteio aleatório para determinar se o investimento terá rendimento.

Cada nível de risco possui uma probabilidade e um percentual de rendimento diferente:

| Nível de risco | Chance de rendimento | Rendimento |
|---|---:|---:|
| Baixo | 85% | 2,5% do valor |
| Médio | 45% | 30% do valor |
| Alto | 2% | 100% do valor |

**Funcionamento:**

1. É gerado um número aleatório entre 0 e 99.
2. O sistema verifica o nível de risco por meio de `risco.equals()`.
3. Cada nível possui uma condição própria para determinar se haverá rendimento.
4. Caso a condição seja atendida, o rendimento é calculado.
5. O rendimento é acrescentado ao saldo utilizando `setSaldo()` e `getSaldo()`.

Por exemplo, em um investimento de risco baixo com valor de R$ 100, o rendimento, quando obtido, será de R$ 2,50.

É importante observar que o método não desconta o valor investido do saldo. Ele utiliza o parâmetro `valor` apenas como base para calcular o rendimento.

### 5. Classe `Main`

A classe `Main` contém o método `main()`, responsável por executar o programa, criar os objetos e realizar as simulações de investimento.

#### Criação dos clientes

Primeiramente, são criados três objetos da classe `Cliente`:

```java
Cliente cliente1 = new Cliente("Amanda", 20,
    new Investimento("001", "1001", 1000.00, "baixo"));

Cliente cliente2 = new Cliente("Pedro", 21,
    new Investimento("001", "1002", 1500.00, "medio"));

Cliente cliente3 = new Cliente("Thais", 34,
    new Investimento("001", "1003", 2000.00, "alto"));
```

Cada cliente recebe:
- Nome.
- Idade.
- Uma conta do tipo `Investimento`.

Apesar de o atributo `conta` ser declarado como `Conta` na classe `Cliente`, ele pode armazenar objetos de `Investimento`, pois essa classe herda de `Conta`.

Isso demonstra o **polimorfismo de subtipo** e o princípio da substituição.

#### Criação dos funcionários

Em seguida, são criados três objetos da classe `Funcionario`:

```java
Funcionario funcionario1 = new Funcionario("Romy", 49,
    new Conta("002", "2001", 1000.00), "Gerente");

Funcionario funcionario2 = new Funcionario("Gabriel", 16,
    new Conta("002", "2002", 1500.00), "Analista");

Funcionario funcionario3 = new Funcionario("Alexandre", 67,
    new Conta("002", "2003", 2000.00), "Diretor");
```

Cada funcionário recebe:
- Nome.
- Idade.
- Uma conta bancária do tipo `Conta`.
- Cargo ocupado no banco.

Como `Funcionario` herda de `Cliente`, ele também possui os atributos e métodos definidos nessa classe.

#### Simulação dos investimentos

Depois da criação dos objetos, é utilizado um laço `for` para repetir as operações dez vezes:

```java
for (int i = 0; i < 10; i++) {
    ((Investimento) cliente1.getConta()).investir(100);
    ((Investimento) cliente2.getConta()).investir(100);
    ((Investimento) cliente3.getConta()).investir(100);

    funcionario1.investimentoEspecial(100);
    funcionario2.investimentoEspecial(100);
    funcionario3.investimentoEspecial(100);
}
```

O laço começa com `i = 0` e continua enquanto `i` for menor que 10. Portanto, cada operação é executada dez vezes.

Para os clientes, o programa:
1. Acessa a conta por meio de `getConta()`.
2. Realiza um cast para `Investimento`.
3. Chama o método `investir(100)`.

O cast é necessário porque `getConta()` retorna uma referência do tipo `Conta`, e o método `investir()` pertence especificamente à classe `Investimento`.

Nesse caso, o cast é válido porque as contas dos três clientes foram criadas como objetos de `Investimento`.

Para os funcionários, o programa chama diretamente `investimentoEspecial(100)`, pois esse método pertence à própria classe `Funcionario`.

Como o laço é executado dez vezes, cada cliente realiza dez tentativas de investimento e cada funcionário realiza dez tentativas de obter o rendimento especial.

#### Exibição dos saldos finais

Ao terminar as simulações, o programa exibe uma mensagem e imprime o saldo de cada cliente e funcionário:

```java
System.out.println("===== SALDOS FINAIS =====");

System.out.println(cliente1.getNome() + ": R$ " + cliente1.getConta().getSaldo());
System.out.println(cliente2.getNome() + ": R$ " + cliente2.getConta().getSaldo());
System.out.println(cliente3.getNome() + ": R$ " + cliente3.getConta().getSaldo());

System.out.println(funcionario1.getNome() + ": R$ " + funcionario1.getConta().getSaldo());
System.out.println(funcionario2.getNome() + ": R$ " + funcionario2.getConta().getSaldo());
System.out.println(funcionario3.getNome() + ": R$ " + funcionario3.getConta().getSaldo());
```

O programa utiliza `getNome()` para obter o nome de cada pessoa e `getConta().getSaldo()` para acessar o saldo da conta associada.

Os valores finais podem variar a cada execução, pois os rendimentos dependem de sorteios aleatórios.

## 🔗 Relação entre as classes

O projeto utiliza duas relações importantes entre as classes: herança e associação.

**Herança:**

- `Funcionario` herda de `Cliente`.
- `Investimento` herda de `Conta`.

**Associação:**

- `Cliente` possui uma referência para `Conta`.
- Como `Funcionario` herda de `Cliente`, também possui uma conta associada.

Representação simplificada:

```text
        Cliente
           ▲
           |
      Funcionario


         Conta
           ▲
           |
      Investimento


        Cliente
           |
           | possui
           ▼
         Conta
```

## 🧠 Conceitos de POO aplicados

| Conceito | Aplicação no projeto |
|---|---|
| Encapsulamento | Atributos declarados como `private`, com getters e setters. |
| Herança | `Funcionario` herda de `Cliente`, e `Investimento` herda de `Conta`. |
| Reutilização de código | As subclasses aproveitam atributos e métodos das superclasses. |
| Associação | A classe `Cliente` possui um objeto `Conta`. |
| Polimorfismo | O atributo `conta`, declarado como `Conta`, pode armazenar um objeto `Investimento`. |
| Construtores | Inicializam os atributos próprios e herdados. |
| `super()` | Chama o construtor da superclasse. |
| Cast | Permite acessar o método específico `investir()` a partir de uma referência `Conta`. |
| `Random` | Gera números aleatórios para simular as chances de rendimento. |

## 📌 Observações sobre a implementação

- Os rendimentos são simulados aleatoriamente, portanto os saldos finais não são fixos.
- O método `investir()` não realiza um débito do valor investido; apenas calcula e adiciona o rendimento ao saldo.
- O método `investimentoEspecial()` também apenas acrescenta o rendimento ao saldo do funcionário.
- Os níveis de risco são comparados exatamente com as strings `"baixo"`, `"medio"` e `"alto"`. Outros valores não correspondem a nenhuma das condições implementadas.
- O cast utilizado no `Main` funciona porque as contas dos clientes foram instanciadas como `Investimento`. Se uma conta comum fosse armazenada nessa referência, o cast para `Investimento` causaria um erro em tempo de execução.