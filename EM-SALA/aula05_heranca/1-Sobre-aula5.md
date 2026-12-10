# Aula 5 — Herança e Polimorfismo

Esta aula de Programação III aborda o conceito de **herança na Programação Orientada a Objetos (POO)**, explicando como reutilizar atributos e métodos de classes existentes, estabelecer relações entre classes e aplicar conceitos como superclasse, subclasse, substituição, casts e modificadores de acesso.

## 📚 Conteúdos abordados

### 1. Herança na POO

A herança é um mecanismo da Programação Orientada a Objetos que permite que uma classe reutilize atributos e métodos de outra classe.

Com ela, não é necessário escrever novamente todo o código que já existe em uma classe. A classe que herda pode aproveitar o que já foi implementado e adicionar novos atributos ou métodos.

A herança introduz alguns conceitos importantes:

- **Superclasse:** classe que fornece atributos e métodos para outra classe. Também pode ser chamada de classe mãe.
- **Subclasse:** classe que herda características de uma superclasse. Também pode ser chamada de classe filha.
- **Redefinição de métodos:** permite que uma subclasse redefina o comportamento de um método herdado.
- **Polimorfismo de subtipo:** permite utilizar objetos de uma subclasse em contextos que esperam objetos da superclasse.

### 2. Exemplo: sistema bancário

Na aula, foi apresentado um problema envolvendo um sistema de banco que pode possuir até 100 contas.

O sistema precisa permitir:
- Criar contas, solicitando as informações do cliente.
- Desativar contas, informando o número da conta.
- Realizar saques, verificando se existe saldo suficiente.
- Realizar depósitos.
- Encerrar o sistema.

Em seguida, o problema foi ampliado para trabalhar com dois tipos de conta:

**Conta Corrente**
- Possui as operações de saque e depósito.

**Conta Poupança**
- Também possui as operações de saque e depósito.
- Possui uma operação adicional para render juros de 1%.

Nesse cenário, as duas classes compartilham características e comportamentos. Por isso, faz sentido utilizar herança.

### 3. Problema da duplicação de código

Sem herança, a classe `Poupanca` precisaria repetir os atributos e métodos que já existem na classe `Conta`.

Isso gera alguns problemas:

- **Duplicação de código:** a classe Poupança teria uma cópia do código da Conta.
- **Manutenção mais difícil:** alterações nas operações compartilhadas precisariam ser feitas em mais de uma classe.
- **Maior complexidade:** a classe Banco precisaria de tratamentos específicos para manipular cada tipo de conta.
- **Falta de representação da relação entre os tipos:** uma poupança também é uma conta, mas essa relação não estaria representada no código.

A herança resolve esse problema ao permitir que `Poupanca` aproveite as características de `Conta`.

### 4. Implementando herança em Java

Em Java, utilizamos a palavra reservada `extends` para indicar que uma classe herda de outra.

Exemplo apresentado na aula:

```java
package banco;

class Poupanca extends Conta {

    public Poupanca(int numero) {
        super(numero);
    }

    public void renderJuros(double taxa) {
        double saldoAtual = getSaldo();
        creditar(saldoAtual * taxa);
    }
}
```

Nesse exemplo:

- `Poupanca` é a subclasse.
- `Conta` é a superclasse.
- `extends Conta` indica que Poupanca herda de Conta.
- `super(numero)` chama o construtor da superclasse, passando o número da conta.
- `renderJuros(double taxa)` é um método específico da classe Poupanca.

A classe `Poupanca` pode utilizar os métodos herdados de `Conta`, como as operações de crédito e débito, sem precisar implementá-los novamente.

#### Palavra reservada `super`

A palavra `super` permite acessar elementos da superclasse.

No exemplo, `super(numero)` chama o construtor de `Conta`, permitindo inicializar a parte herdada do objeto.

Quando não existe uma chamada explícita a outro construtor da superclasse, Java tenta inserir automaticamente uma chamada a `super()`.

Isso exige que a superclasse possua um construtor sem argumentos acessível. Caso contrário, ocorrerá um erro de compilação.

### 5. Aplicabilidade da herança

A herança possui algumas aplicações importantes:

**Reuso de código**
- Tudo que a superclasse disponibiliza para a subclasse pode ser aproveitado.
- O desenvolvimento pode se basear em funcionalidades que já estão prontas.

**Extensibilidade**
- A subclasse pode adicionar novos atributos e métodos.
- Algumas operações herdadas podem ser redefinidas para apresentar comportamentos específicos.

**Comportamento**
- Objetos da subclasse também se comportam como objetos da superclasse.

### 6. Princípio da Substituição

O princípio da substituição estabelece que objetos de uma subclasse podem ser utilizados no lugar de objetos da superclasse.

No exemplo do sistema bancário:

- Toda `Poupanca` é uma `Conta`.
- Porém, nem toda `Conta` é uma `Poupanca`.

Isso significa que uma variável do tipo `Conta` pode receber um objeto do tipo `Poupanca`.

```java
Poupanca p;
p = new Poupanca("21.342-7");

p.creditar(500.87);
p.debitar(45.00);

System.out.println(p.getSaldo());
```

Também é possível fazer:

```java
Conta c;
c = new Poupanca("21.342-7");

c.creditar(500.87);
c.debitar(45.00);

System.out.println(c.getSaldo());
```

No segundo exemplo, a variável `c` é do tipo `Conta`, mas está armazenando um objeto que foi criado como `Poupanca`.

Assim, os métodos disponíveis por meio da referência `Conta` podem ser utilizados normalmente.

### 7. Substituição e Casts

Embora uma variável da superclasse possa receber um objeto da subclasse, o contrário exige atenção.

Quando uma variável é declarada como `Conta`, ela não permite acessar diretamente métodos exclusivos de `Poupanca`, como `renderJuros()`.

Para acessar esse método, é necessário realizar um **cast**, convertendo explicitamente a referência para o tipo `Poupanca`.

Exemplo:

```java
Conta c;
c = new Poupanca("21.342-7");

((Poupanca) c).renderJuros(0.01);

System.out.println(c.getSaldo());
```

O trecho `(Poupanca) c` realiza o cast da referência `c` para o tipo `Poupanca`.

É importante lembrar que o cast não transforma um objeto de um tipo em outro. Ele apenas permite tratar a referência como um tipo mais específico, desde que o objeto realmente seja compatível com esse tipo.

### 8. Verificação de tipo com `instanceof`

Antes de realizar um cast, é recomendado verificar se o objeto pertence ao tipo desejado.

Para isso, Java possui o operador `instanceof`.

Ele verifica se um objeto é de determinada classe ou de um tipo compatível, retornando `true` ou `false`.

Exemplo:

```java
Conta c = procura("123.45-8");

if (c instanceof Poupanca) {
    ((Poupanca) c).renderJuros(0.01);
} else {
    System.out.print("Poupanca inexistente!");
}
```

Nesse exemplo:

1. O sistema procura uma conta.
2. O operador `instanceof` verifica se ela é uma `Poupanca`.
3. Se for, o cast é realizado e o método `renderJuros()` é chamado.
4. Caso contrário, é exibida uma mensagem.

**Atenção:** o uso excessivo de `instanceof` e casts pode prejudicar o aproveitamento do polimorfismo. Por isso, a aula recomenda utilizar esses recursos o mínimo possível.

### 9. Herança padrão em Java

Toda classe criada em Java possui uma superclasse.

Quando não utilizamos `extends` para indicar outra classe, a classe herda automaticamente de `Object`.

A classe `Object` é a classe base da hierarquia de classes do Java e é a única que não herda de nenhuma outra classe.

Exemplo:

```java
class Pessoa {
    // Atributos e métodos
}
```

Mesmo sem escrever `extends Object`, a classe `Pessoa` herda de `Object` implicitamente.

### 10. Herança e modificadores de acesso

Os modificadores de acesso determinam quais classes podem acessar atributos e métodos.

Na herança, é importante entender principalmente o funcionamento de `protected` e `private`.

**Modificador `protected`**

É semelhante ao acesso de pacote, mas também permite acesso por subclasses que estejam fora do pacote.

Características:
- Pode ser acessado por classes dentro do mesmo pacote.
- Pode ser acessado por subclasses localizadas em outros pacotes.
- É útil na construção de bibliotecas.

A aula apresenta a classe `Calendar` como exemplo.

**Modificador `private`**

Os métodos e atributos `private` de uma superclasse só podem ser acessados diretamente pela própria superclasse.

Isso significa que uma subclasse não consegue acessar diretamente esses elementos apenas por herdar da classe.

### 11. Classes e métodos `final`

A palavra reservada `final` pode ser utilizada em classes e métodos para impedir determinadas alterações por herança.

**Classe `final`**

Uma classe declarada como `final` não pode possuir subclasses.

Exemplo:

```java
final class GeradorSenhas {

}
```

Nesse caso, nenhuma outra classe poderá utilizar `extends GeradorSenhas`.

A aula cita `String` como exemplo de classe `final`. Esse recurso também pode ser utilizado por questões de segurança.

**Método `final`**

Um método declarado como `final` não pode ser redefinido por uma subclasse.

Assim, a subclasse pode herdar e utilizar o método, mas não pode alterar sua implementação por meio de sobrescrita.

### 12. Exercício proposto na aula

A aula apresenta um exercício para praticar herança.

**Primeira classe: `Estudante`**

Criar uma classe chamada `Estudante` com os seguintes atributos:

- `nome`
- `idade`
- `mensalidade`

Também deve possuir um método para exibir uma mensagem com os dados do estudante:

```text
Ola, meu nome e: <nome>, tenho <idade> anos e minha mensalidade é R$ <mensalidade>
```

**Segunda classe: `Monitor`**

Criar uma classe chamada `Monitor` que herda de `Estudante`.

Além dos atributos herdados, deve possuir:

- `horario`: representa o horário da monitoria.

Por fim, implementar o método `imprimirHorario()`, responsável por exibir o horário de monitoria.

Esse exercício permite praticar a criação de uma superclasse, a utilização de `extends` e a adição de atributos e métodos específicos em uma subclasse.