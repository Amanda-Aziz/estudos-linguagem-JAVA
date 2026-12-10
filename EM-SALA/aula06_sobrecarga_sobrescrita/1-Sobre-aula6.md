# Aula 06 — Sobrecarga e Sobre-escrita em Java

Esta aula aborda dois conceitos importantes da Programação Orientada a Objetos em Java: **sobrecarga (Overloading)** e **sobre-escrita (Overriding)**. Também são revisados os conceitos de herança e polimorfismo, utilizando como exemplo um sistema bancário com diferentes tipos de contas.

O objetivo é compreender como métodos podem possuir o mesmo nome, mas apresentar comportamentos diferentes, seja por meio de parâmetros distintos ou pela redefinição de métodos herdados de uma superclasse.

## 📚 Conteúdos abordados

### 1. Revisão de herança e polimorfismo

Inicialmente, foi realizada uma revisão dos conteúdos da aula anterior:

- **Herança:** permite que uma classe herde atributos e métodos de outra classe, possibilitando o reaproveitamento de código.
- **Polimorfismo:** permite que objetos de diferentes classes sejam tratados por meio de um tipo em comum, apresentando comportamentos específicos.
- **Visibilidade protected:** permite o acesso aos membros de uma classe pelas subclasses, respeitando as regras de visibilidade do Java.

Esses conceitos são utilizados como base para compreender a sobrecarga e a sobre-escrita de métodos.

### 2. Sistema bancário com diferentes tipos de conta

Foi apresentado novamente o problema de desenvolvimento de um sistema bancário, no qual um banco pode possuir até 100 contas.

O sistema deve permitir:

- Criar contas, solicitando as informações do cliente.
- Desativar contas, informando o número da conta.
- Realizar saques, verificando se existe saldo suficiente.
- Realizar depósitos, informando o número da conta e o valor.
- Encerrar a execução do programa.

Posteriormente, o problema foi ampliado para trabalhar com diferentes tipos de contas:

**Conta Corrente**

Permite realizar as mesmas operações básicas do sistema bancário, como saques e depósitos.

**Conta Poupança**

Também permite as operações básicas, mas possui uma funcionalidade adicional para render 1%.

**Conta Imposto**

Foi proposta uma atividade para adicionar um novo tipo de conta, na qual é descontado um percentual de 0,1% de imposto durante as operações de saque e depósito.

### 3. Solução inicial para a Conta Imposto

Uma primeira solução apresentada foi criar métodos específicos na classe `ContaImposto`, responsáveis por realizar as operações considerando o desconto do imposto.

Foram sugeridos dois métodos:

- `sacaComImposto()`: realiza o saque considerando um valor adicional referente ao imposto.
- `depositoComImposto()`: realiza o depósito descontando o percentual de imposto do valor informado.

Entretanto, essa solução apresenta um problema: enquanto as outras contas utilizam os métodos tradicionais de saque e depósito, a Conta Imposto precisa utilizar métodos com nomes diferentes.

Seria mais interessante utilizar os mesmos métodos, permitindo que cada tipo de conta apresente seu próprio comportamento.

Essa necessidade introduz o conceito de **Overriding (Sobre-escrita)**.

### 4. Sobre-escrita de métodos (Overriding)

A sobre-escrita, também conhecida como `Overriding`, consiste em redefinir um método herdado de uma superclasse dentro de uma subclasse.

Para que ocorra a sobre-escrita, o novo método deve possuir a mesma assinatura do método original, ou seja, o mesmo nome e os mesmos parâmetros.

**Características:**

- O método é herdado de uma superclasse.
- A subclasse redefine o comportamento desse método.
- O nome e os parâmetros devem ser os mesmos.
- O método redefinido deve preservar a semântica do método original.

A semântica está relacionada ao comportamento do método, considerando o estado inicial e o estado final do objeto após sua execução.

Portanto, a sobre-escrita permite que uma classe especializada modifique a implementação de um método herdado, mantendo sua finalidade.

### 5. Polimorfismo e ligações dinâmicas

A aula também apresenta o funcionamento do polimorfismo associado às ligações dinâmicas.

Quando existem métodos com o mesmo nome em diferentes classes, surge a seguinte questão: qual versão do método deve ser executada?

No caso da sobre-escrita, a escolha acontece dinamicamente, ou seja, durante o tempo de execução do programa.

Essa escolha é baseada no **tipo real do objeto que recebe a chamada do método**, e não no tipo da variável utilizada para referenciá-lo.

Isso permite que diferentes objetos respondam à mesma chamada de método com comportamentos específicos.

### 6. Sobrecarga de métodos (Overloading)

A sobrecarga, também conhecida como `Overloading`, permite definir vários métodos com o mesmo nome dentro de uma mesma classe, desde que possuam parâmetros diferentes.

Diferentemente da sobre-escrita, a sobrecarga não exige herança.

A diferença entre os métodos pode estar:

- Na quantidade de parâmetros.
- Nos tipos dos parâmetros.
- Na ordem dos tipos dos parâmetros.

A escolha do método que será executado acontece com base nos argumentos informados durante a chamada.

**Exemplo apresentado na aula:**

```java
class Formatacao {

    static String formatar(double d, int precisao) {
        // Implementação
    }

    static String formatar(double d) {
        // Implementação
    }

    static String formatar(int d) {
        // Implementação
    }
}
```

Nesse exemplo, existem três métodos chamados `formatar()`, mas cada um recebe parâmetros diferentes.

**Chamadas dos métodos:**

```java
// Chama o primeiro método
String s1 = formatar(10.0, 2);

// Chama o terceiro método
String s2 = formatar(99);
```

O Java identifica qual método deve ser executado analisando os tipos e a quantidade de argumentos recebidos.

A sobrecarga também pode ser aplicada aos construtores de uma classe, permitindo diferentes formas de inicializar um objeto.

### 7. Exemplo de sobrecarga e sobre-escrita: Conta Bonificada

Para demonstrar a aplicação dos conceitos, foi apresentado o exemplo de uma Conta Bonificada.

Nesse tipo de conta, a operação de crédito possui um comportamento diferente das demais contas.

Ao realizar um crédito, o sistema:

- Acumula um valor de bônus.
- Realiza o crédito na conta.

O exemplo apresenta três operações principais:

- `creditar`: adiciona um valor ao saldo e acumula o bônus.
- `renderBonus()`: transfere o bônus acumulado para o saldo da conta.
- `debitar`: realiza a retirada de valores da conta.

**Exemplo do funcionamento apresentado nos slides:**

Inicialmente, a conta possui:

- Saldo: 875,32
- Número: 21.342-7
- Bônus: 11,80

Ao executar `creditar(20.0)`, o saldo passa para 895,32 e o bônus aumenta para 12,00.

Posteriormente, ao executar `renderBonus()`, o bônus acumulado é transferido para o saldo:

- Saldo anterior: 875,32
- Bônus acumulado: 11,80
- Saldo após render o bônus: 887,12
- Bônus após a operação: 0,00

Esse exemplo demonstra como uma classe pode apresentar comportamentos específicos para determinadas operações, utilizando os conceitos de orientação a objetos estudados na aula.

### 8. Diferença entre Overloading e Overriding

Apesar de possuírem nomes semelhantes, os dois conceitos apresentam diferenças importantes.

| Característica | Overloading | Overriding |
|---|---|---|
| Nome do método | Igual | Igual |
| Parâmetros | Diferentes | Mesmos parâmetros |
| Herança | Não é obrigatória | Está relacionada à herança |
| Finalidade | Criar diferentes versões de um método | Redefinir um método herdado |
| Escolha do método | Baseada nos argumentos | Baseada no tipo real do objeto |

**Resumo:**

- `Overloading`: mesmo nome, parâmetros diferentes.
- `Overriding`: mesmo nome e mesma assinatura, com redefinição do comportamento herdado.

## 📝 Revisão da aula

Ao final, foram retomados os seguintes assuntos:

- Herança e criação de novos tipos.
- Sobrecarga de métodos (`Overloading`).
- Sobre-escrita de métodos (`Overriding`).
- Polimorfismo e ligações dinâmicas.
- Aplicação dos conceitos em diferentes tipos de contas bancárias.