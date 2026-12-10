# Aula 09 — Classes Abstratas e Interfaces em Java

Nesta aula, estudaremos dois conceitos importantes da Programação Orientada a Objetos: **classes abstratas** e **interfaces**.

Esses recursos permitem organizar melhor a estrutura de um sistema, reaproveitar código, definir contratos e trabalhar com polimorfismo.

## 📚 Conteúdos abordados

### 1. Revisão da aula anterior

Na aula anterior, foram estudados:

- Herança;
- Sobrecarga e sobre-escrita;
- Projetos com várias aplicações.

Nesta aula, esses conceitos serão utilizados para compreender como estruturar hierarquias de classes e definir comportamentos que diferentes classes devem implementar.

### 2. O problema da herança: Conta Bonificada

Considere um sistema bancário com uma classe `Conta` e suas subclasses.

Uma conta bonificada possui um comportamento diferente no método `creditar()`:

- Acumula o bônus;
- Realiza o crédito na conta.

Também existe o método `renderBonus()`, responsável por incorporar o bônus ao saldo.

Esse exemplo mostra que algumas subclasses podem modificar o comportamento herdado.

#### 2.1. Efeito colateral

O efeito colateral é um fenômeno que interfere em uma situação além do esperado, provocando algo como consequência do evento principal.

No contexto da programação, é importante observar se a alteração de um método produz consequências que afetam outras partes do sistema.

#### 2.2. Subclasses e comportamento

Os objetos de uma subclasse devem se comportar como os objetos da superclasse.

Por isso:

- Redefinições de métodos devem preservar o comportamento (semântica) do método original;
- Alterações no comportamento podem impactar a manutenção e a evolução do software.

O material apresenta exemplos de subclasses de `Conta`:

- `Poupanca`;
- `ContaBonificada`;
- `ContaImposto`.

Cada uma pode apresentar comportamentos diferentes, mas é necessário observar se a redefinição dos métodos preserva o comportamento esperado.

### 3. Repensando a estrutura das classes

Uma alternativa apresentada é reorganizar a hierarquia de contas.

A ideia é criar uma classe mais geral, chamada `ContaGeral`, contendo atributos e comportamentos comuns.

A partir dela, outras classes podem ser definidas:

- `ContaCorrente`;
- `ContaImposto`;
- `Poupanca`;
- `ContaBonificada`.

Entretanto, surge uma questão: seria possível criar objetos diretamente da classe `ContaGeral`?

**Não.** Ela representa um tipo geral, mas não deve ser instanciada diretamente.

Isso nos leva ao conceito de tipo abstrato.

### 4. Classe abstrata

Uma classe abstrata é um tipo especial de classe que pode ser utilizado na estrutura do sistema, mas **não pode ser instanciado**.

Em Java, uma classe abstrata é declarada utilizando a palavra-chave `abstract`.

#### 4.1. Características

Uma classe abstrata:

- Não pode ser instanciada;
- Pode possuir atributos;
- Pode definir construtores;
- Pode possuir métodos concretos, ou seja, métodos com implementação;
- Pode possuir métodos abstratos, que não apresentam implementação;
- Serve como base para outras classes.

#### 4.2. Métodos abstratos

Um método abstrato é declarado sem corpo, ou seja, sem implementação.

A implementação deverá ser fornecida pela subclasse.

Exemplo:

```java
public abstract class Nome_da_Classe {

    int atributo1;
    int atributo2;

    public void metodo1() {
        // Código do método
    }

    public abstract void metodoAbstrato();
}
```

Observe que:

- `abstract` indica que a classe ou o método é abstrato;
- `metodo1()` é concreto, pois possui implementação;
- `metodoAbstrato()` não possui corpo e deverá ser implementado por uma subclasse concreta.

#### 4.3. Exemplo prático: ContaGeral

O material apresenta uma classe abstrata para representar uma conta bancária:

```java
public abstract class ContaGeral {

    protected int numero;
    protected double saldo;
    protected boolean status;

    public ContaGeral(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
        status = true;
    }

    public ContaGeral(int numero) {
        this.numero = numero;
        this.saldo = 0.0;
        status = true;
    }

    public void desativar() {
        status = false;
    }

    public int getNumero() {
        return this.numero;
    }
}
```

Mesmo não podendo ser instanciada, `ContaGeral` possui construtores. Eles permitem que as subclasses reutilizem a inicialização dos atributos.

#### 4.4. Declarando métodos abstratos

Uma classe abstrata também pode definir operações que deverão ser implementadas pelas subclasses.

Exemplo apresentado no material:

```java
public abstract class Conta {

    public int getNumero() {
        return this.numero;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public abstract void creditar(double valor);

    public abstract boolean debitar(double valor);
}
```

Os métodos `creditar()` e `debitar()` são abstratos. Portanto, as subclasses deverão fornecer suas implementações, caso sejam classes concretas.

#### 4.5. Implementação nas subclasses

Uma subclasse pode herdar de `ContaGeral` e implementar os métodos necessários.

Exemplo simplificado de `Conta`:

```java
class Conta extends ContaGeral {

    public Conta(int numero, double saldo) {
        super(numero, saldo);
    }

    public Conta(int numero) {
        super(numero);
    }

    public boolean debitar(double valor) {
        if (saldo >= valor && status) {
            this.saldo -= valor;
            return true;
        } else {
            return false;
        }
    }
}
```

A palavra-chave `super` é utilizada para chamar os construtores da superclasse.

O método `debitar()` verifica se existe saldo suficiente e se a conta está ativa antes de realizar o débito.

#### 4.6. Outro exemplo: ContaImposto

O material apresenta também uma conta que desconta um imposto durante o débito.

```java
public class ContaImposto extends ContaGeral {

    public static final double TAXA = 0.001;

    public ContaImposto(int n) {
        super(n, 0);
    }

    public ContaImposto(int n, double s) {
        super(n, s);
    }

    public boolean debitar(double valor) {
        double imposto = valor * TAXA;

        if (saldo >= valor && status) {
            this.saldo -= valor + imposto;
            return true;
        } else {
            return false;
        }
    }
}
```

A taxa é calculada multiplicando o valor do débito por `TAXA`. Depois, o valor do débito somado ao imposto é descontado do saldo.

### 5. Propriedades das classes abstratas

O material destaca algumas regras importantes:

1. Uma classe abstrata não pode ser instanciada.
2. Mesmo sem poder ser instanciada, pode definir construtores para permitir o reuso.
3. Qualquer classe com um ou mais métodos abstratos é automaticamente uma classe abstrata.
4. Uma classe que herda de uma classe abstrata deve redefinir todos os métodos abstratos. Caso contrário, também deverá ser declarada abstrata.
5. Métodos `private`, `static` e `final` não podem ser abstratos.
6. Uma classe `final` não pode conter métodos abstratos.
7. Uma classe pode ser declarada como `abstract` mesmo sem possuir métodos abstratos. Nesse caso, permite o reuso, mas não permite a instanciação.

#### 5.1. Classe abstrata e polimorfismo

O polimorfismo permite utilizar uma referência do tipo abstrato para apontar para objetos de subclasses diferentes.

Exemplo apresentado na aula:

```java
public static void main(String args[]) {

    ContaAbstrata ca1, ca2;

    ca1 = new ContaBonificada(213427);
    ca2 = new ContaImposto(219878);

    ca1.debitar(500);
    ca2.debitar(500);

    System.out.println(ca1.getSaldo());
    System.out.println(ca2.getSaldo());
}
```

Observe que:

- `ca1` e `ca2` são referências do tipo `ContaAbstrata`;
- `ca1` recebe um objeto `ContaBonificada`;
- `ca2` recebe um objeto `ContaImposto`;
- Cada objeto executa o comportamento correspondente à sua classe.

#### 5.2. Utilização das classes abstratas

As classes abstratas ajudam a:

- Estruturar sistemas com hierarquias consistentes de classes;
- Simplificar o reuso de código;
- Definir contratos a serem realizados pelas subclasses;
- Tornar o polimorfismo mais claro.

### 6. Interfaces

As interfaces aparecem como uma solução para situações em que diferentes classes precisam oferecer os mesmos métodos, mesmo que não estejam relacionadas por herança.

O exemplo apresentado é o de um auditor bancário.

#### 6.1. Exemplo: Auditor Bancário

O sistema auditor avalia a saúde financeira dos bancos.

Para isso:

- Calcula a média de investimento por conta;
- Se a média for menor que `500.00`, o banco não está saudável.

O cálculo utiliza duas operações:

- Número de contas do banco;
- Saldo total de todas as contas.

O material apresenta inicialmente uma classe `Auditor` que recebe um objeto `Banco`:

```java
public class Auditor {

    final static double MINIMO = 500.00;

    public boolean investigaBanco(Banco b) {
        double sm;

        sm = b.saldoTotal() / b.numContas();

        return (sm > MINIMO);
    }
}
```

#### 6.2. O problema da duplicação de código

E se existirem diferentes tipos de banco?

Por exemplo:

- Banco de Investimentos;
- Banco de Seguros.

Se cada método receber um tipo específico de banco, será necessário repetir a implementação da investigação.

Isso provoca duplicação desnecessária de código.

O ideal seria que o mesmo auditor pudesse investigar qualquer banco que possuísse as operações necessárias para calcular o número de contas e o saldo total.

Esse problema é especialmente relevante quando as classes envolvidas não estão relacionadas por uma hierarquia de herança.

#### 6.3. Solução: interfaces

Uma interface define um tipo de forma abstrata, indicando as assinaturas dos métodos que os objetos daquele tipo devem oferecer.

Ela estabelece um **contrato** que deverá ser seguido pelas classes que a implementam.

Características apresentadas no material:

- Define assinaturas de métodos;
- Os métodos declarados não possuem implementação;
- As classes que implementam a interface fornecem as implementações;
- Não possui construtores;
- Não permite criar objetos diretamente.

#### 6.4. Declarando uma interface

Em Java, utiliza-se a palavra-chave `interface`.

Exemplo:

```java
interface Nome_Interface {

    // Assinaturas dos métodos

}
```

Exemplo da interface `QualquerBanco`:

```java
interface QualquerBanco {

    double saldoTotal();

    int numContas();

}
```

Essa interface estabelece que uma classe que a implemente deverá oferecer os métodos `saldoTotal()` e `numContas()`.

### 7. Tipo e subtipo

Classes e interfaces são tipos.

Também são utilizados os conceitos de supertipo e subtipo:

- **Supertipo:** interface;
- **Subtipo:** classe que implementa uma interface ou interface que estende outra interface.

As interfaces permitem uma forma de herança múltipla, chamada no material de **herança múltipla de assinatura**.

#### 7.1. Interface estendendo outras interfaces

Uma interface pode estender várias interfaces:

```java
interface I extends I1, I2, ..., In {

    // Assinaturas de novos métodos

}
```

#### 7.2. Classe implementando interfaces

Uma classe pode herdar de uma classe e implementar várias interfaces:

```java
class C1 extends C2 implements I1, I2, ..., In {

    // Implementações

}
```

Nesse exemplo:

- `C1` é subtipo de `C2`;
- `C1` também é subtipo de `I1`, `I2` e das demais interfaces implementadas.

**Diferença importante:** uma classe pode estender apenas uma classe, mas pode implementar várias interfaces.

### 8. Interfaces e métodos

O material apresenta as seguintes propriedades:

- Todos os métodos de uma interface são implicitamente abstratos e públicos;
- Os métodos de interfaces não podem ser declarados como `static`;
- Não podem ser `final`;
- Não podem ser `private`;
- Não podem ser `protected`.

#### 8.1. Atributos em interfaces

Segundo o material, interfaces não podem conter atributos comuns.

A exceção são os atributos `static final`, que representam constantes.

Exemplo:

```java
public interface Banco {

    public static final int MAX_CONTAS = 100;

}
```

Antes do suporte dado a tipos enumeráveis, interfaces eram utilizadas como repositórios de constantes. Atualmente, essa prática é desaconselhada pelo material.

#### 8.2. Vantagens das interfaces

As interfaces ajudam a evitar duplicação de código por meio da definição de um tipo genérico, que pode ser implementado por várias classes não relacionadas.

Assim:

- Uma interface pode agrupar objetos de diferentes classes;
- Essas classes não precisam compartilhar código por herança;
- Cada classe pode possuir uma implementação diferente dos métodos;
- O mesmo código pode trabalhar com objetos de classes distintas por meio do tipo da interface.

#### 8.3. Exemplo de uso

O material apresenta uma classe `Circulo` que estende `Forma` e implementa três interfaces:

```java
class Circulo extends Forma
    implements Selecao, Rotacao, Movimentacao {

    // ...

}
```

Também apresenta o uso de `instanceof` para verificar os tipos:

```java
Circulo c = new Circulo();

res1 = c instanceof Circulo;
res2 = c instanceof Selecao;
res3 = c instanceof Rotacao;
res4 = c instanceof Movimentacao;
```

Nesse exemplo, os resultados são verdadeiros, pois o objeto é um `Circulo`, que também implementa as três interfaces.

### 9. Classes abstratas vs. interfaces

As duas estruturas permitem definir tipos abstratos, mas possuem finalidades diferentes.

| Classes abstratas | Interfaces |
|---|---|
| Agrupam objetos com implementações compartilhadas. | Agrupam objetos com implementações diferentes. |
| Permitem definir novas classes por herança de código. | Permitem definir contratos por assinaturas de métodos. |
| Utilizam herança simples de classes. | Permitem herança múltipla de assinaturas. |
| Uma classe só pode ter uma superclasse. | Uma classe pode implementar várias interfaces. |

#### 9.1. Quando utilizar cada uma?

**Classe abstrata:**

É adequada quando diferentes subclasses compartilham atributos, métodos e implementações, permitindo reaproveitar código em uma classe-base.

**Interface:**

É adequada quando classes diferentes precisam oferecer determinadas operações, mesmo sem compartilhar uma hierarquia de herança ou uma implementação comum.

### 10. Exercícios propostos na aula

O PDF apresenta uma atividade prática envolvendo classes abstratas, interfaces, herança e `ArrayList`.

#### Exercício 1 — Classe ContaBancaria

Crie uma classe abstrata `ContaBancaria` que contenha:

- Atributo `numero` da conta;
- Atributo `saldo`;
- Método abstrato `sacar`, que recebe um parâmetro `double`;
- Método abstrato `depositar`, que recebe um parâmetro `double`.

#### Exercício 2 — Conta Corrente e Conta Poupança

Crie as classes `ContaCorrente` e `ContaPoupanca`, que herdam de `ContaBancaria`.

**Conta Corrente:**

- Possui o atributo `taxaDeOperação`;
- A taxa é descontada sempre que um saque ou depósito é realizado;
- Não pode permitir que o saldo fique negativo.

**Conta Poupança:**

- Possui o atributo `limite`;
- O limite oferece crédito adicional ao correntista;
- Pode permitir um saque maior que o saldo atual;
- O saldo pode ficar negativo, desde que não ultrapasse o limite.

#### Exercício 3 — Interface Imprimível

Crie uma interface `Imprimivel` que declare o método:

```java
void mostrarDados();
```

Faça as classes `ContaCorrente` e `ContaPoupanca` implementarem essa interface.

Na implementação do método, mostre os atributos de cada conta.

#### Exercício 4 — Classe executável e relatório

Crie uma classe executável na qual:

1. Instancie duas contas, uma de cada tipo;
2. Credite algum valor nas duas contas;
3. Efetue um saque;
4. Na conta poupança, faça um saque maior que o saldo atual;
5. Crie um objeto `Relatorio`;
6. Execute o método `gerarRelatorio` para cada conta criada.

#### Exercício 5 — Transferência entre contas

Incremente a classe `ContaBancaria` com o método `transferir`.

Esse método deverá receber:

- O valor da transferência (`double`);
- Um objeto do tipo `ContaBancaria`.

A transferência deverá retirar o valor da conta atual e depositá-lo na conta informada, utilizando os métodos `sacar()` e `depositar()`.

#### Exercício 6 — Classe Banco

Crie uma classe `Banco` que possua um `ArrayList` de contas bancárias.

Implemente os métodos:

- `inserir`: recebe um objeto conta e o insere no `ArrayList`;
- `remover`: recebe um objeto conta e o remove do `ArrayList`;
- `procurarConta`: recebe um número inteiro representando o número da conta e retorna o objeto correspondente, caso exista, ou `null`, caso contrário.

O banco deverá aceitar contas correntes e contas poupança.

#### Exercício 7 — Banco implementando Imprimível

Faça a classe `Banco` implementar a interface `Imprimivel`.

A implementação do método `mostrarDados()` deverá executar o método `mostrarDados()` de cada conta armazenada no banco.

### 11. Revisão geral

#### Classes abstratas

- Não podem ser instanciadas;
- Podem possuir atributos e métodos;
- Podem possuir construtores;
- Podem ter métodos concretos e abstratos;
- Servem como base para outras classes;
- Uma subclasse concreta deve implementar os métodos abstratos herdados.

#### Interfaces

- Definem assinaturas de métodos;
- Estabelecem contratos que as classes devem seguir;
- Podem ser implementadas por várias classes;
- Permitem que classes sem relação de herança compartilhem um mesmo tipo;
- Uma classe pode implementar várias interfaces.

#### Principal diferença

A classe abstrata é utilizada quando existe compartilhamento de estrutura e implementação entre classes.

A interface é utilizada para definir comportamentos que diferentes classes devem oferecer, mesmo que não compartilhem uma hierarquia de herança.

**Ideia central da aula:** classes abstratas e interfaces ajudam a organizar sistemas, reduzir duplicação de código e tornar o polimorfismo mais flexível.
