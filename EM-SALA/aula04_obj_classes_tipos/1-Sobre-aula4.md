# Aula 04 — Objetos, Classes e Tipos

Nesta aula de Programação III, revisamos os conceitos de classes e objetos e estudamos a relação entre classes e tipos em Java. Também foram apresentados os tipos básicos da linguagem, enumerações, encapsulamento, modificadores de visibilidade e organização de classes por meio de pacotes.

## 📚 Conteúdos abordados

### 1. Classe, Objeto e Tipo

Uma **classe** é uma estrutura que define as características e os comportamentos que seus objetos podem possuir.

Um **objeto** é uma instância de uma classe, ou seja, uma representação concreta que possui valores próprios para seus atributos.

Já um **tipo** define as propriedades e os comportamentos compartilhados por seus elementos.

Exemplo:

```java
public class Pessoa {
    String nome;
    int idade;

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome);
    }
}
```

Criando um objeto:

```java
Pessoa pessoa = new Pessoa();

pessoa.nome = "Ana";
pessoa.idade = 20;

pessoa.apresentar();
```

Nesse exemplo:
- `Pessoa` é a classe e também o tipo da variável.
- `pessoa` é a referência que armazena o objeto.
- `new Pessoa()` cria uma nova instância da classe.

**Importante:** classes definem tipos, mas nem todo tipo é uma classe. Em Java, por exemplo, existem também tipos primitivos e tipos enumerados.

### 2. Tipos de Dados em Java

Os tipos de dados são divididos em duas categorias principais:

**Tipos primitivos:**

Armazenam valores simples, como números, caracteres e valores lógicos.

| Categoria | Tipos |
|---|---|
| Inteiros | `byte`, `short`, `int`, `long` |
| Ponto flutuante | `float`, `double` |
| Caractere | `char` |
| Lógico | `boolean` |

Exemplo:

```java
int idade = 20;
double altura = 1.70;
char letra = 'A';
boolean estudante = true;
```

**Tipos não primitivos (referência):**

Representam objetos e estruturas mais complexas.

Exemplos:
- `String`
- Arrays
- Classes criadas pelo programador
- Enumerações

```java
String nome = "Ana";
int[] numeros = {1, 2, 3};
```

### 3. Tipagem em Java

Java é considerada uma linguagem **fortemente tipada**. Isso significa que as variáveis possuem tipos definidos e que o compilador verifica se as operações realizadas são compatíveis com esses tipos.

Exemplo:

```java
int numero = 10;
String texto = "Olá";

// Erro: não é possível atribuir uma String a um int
numero = texto;
```

A verificação dos tipos acontece durante a compilação, ajudando a identificar incompatibilidades antes da execução do programa.

### 4. Enumerações (Enum)

Uma enumeração, declarada com a palavra-chave `enum`, permite criar um tipo com um conjunto limitado de valores predefinidos.

Sua declaração é semelhante à de uma classe, e seus elementos são separados por vírgulas.

Exemplo:

```java
public enum DiasDaSemana {
    DOMINGO,
    SEGUNDA,
    TERCA,
    QUARTA,
    QUINTA,
    SEXTA,
    SABADO
}
```

Utilizando o enum:

```java
public class Main {
    public static void main(String[] args) {
        DiasDaSemana dia;

        dia = DiasDaSemana.DOMINGO;

        System.out.println("Dia selecionado: " + dia);
    }
}
```

A saída será:

```text
Dia selecionado: DOMINGO
```

O enum pode ser utilizado como tipo de uma variável, limitando os valores possíveis aos elementos declarados.

#### 4.1. Enum como classe

Em Java, um `enum` é um tipo especial de classe. Por isso, também pode possuir atributos, construtores e métodos.

Exemplo:

```java
public enum DiasDaSemana {
    DOMINGO(2),
    SEGUNDA(1),
    TERCA(1),
    QUARTA(1),
    QUINTA(1),
    SEXTA(1),
    SABADO(1.5f);

    private float multiplicadorHora;

    DiasDaSemana(float multiplicador) {
        this.multiplicadorHora = multiplicador;
    }

    public float getMultiplicadorHora() {
        return multiplicadorHora;
    }
}
```

Utilizando os valores:

```java
public class Main {
    public static void main(String[] args) {
        DiasDaSemana dia = DiasDaSemana.SABADO;

        float salarioBase = 1000;

        System.out.println(
            salarioBase * dia.getMultiplicadorHora()
        );
    }
}
```

Algumas vantagens das enumerações:
- **Type safety:** restringe os valores possíveis aos definidos no enum.
- **Legibilidade:** torna o código mais fácil de compreender.
- **Imutabilidade:** os elementos da enumeração são constantes.

Os construtores de enumerações não podem ser públicos ou protegidos; são privados ou possuem visibilidade padrão (*package-private*).

### 5. Encapsulamento

O **encapsulamento** consiste em reunir dados e comportamentos dentro de uma classe, ocultando seus detalhes internos de implementação.

Também é conhecido como *information hiding*.

Na orientação a objetos:
- Os dados de um objeto são chamados de campos de instância ou atributos.
- Os procedimentos que operam sobre esses dados são chamados de métodos.
- Um objeto é uma instância de uma classe com valores específicos em seus campos.
- O conjunto desses valores representa o estado atual do objeto.
- A execução de um método pode modificar o estado do objeto.

Exemplo:

```java
public class Pessoa {
    private String cafeDaManha;

    public void setCafeDaManha(String alimento) {
        cafeDaManha = alimento;
    }

    public String getCafeDaManha() {
        return cafeDaManha;
    }
}
```

Utilizando a classe:

```java
Pessoa pessoa = new Pessoa();

pessoa.setCafeDaManha("Pão e café");

System.out.println(pessoa.getCafeDaManha());
```

Nesse exemplo, o atributo `cafeDaManha` é privado. Portanto, o acesso a ele acontece por meio dos métodos disponibilizados pela classe.

### 6. Modificadores de Visibilidade

A **visibilidade** é uma técnica utilizada para promover o encapsulamento, controlando quais partes do programa podem acessar atributos, métodos e classes.

Java possui quatro níveis principais de acesso:

| Modificador | Acesso |
|---|---|
| `public` | Pode ser acessado de qualquer pacote. |
| `private` | Pode ser acessado somente dentro da própria classe. |
| `protected` | Pode ser acessado no mesmo pacote e por subclasses, inclusive em outros pacotes, respeitadas as regras de herança. |
| Sem modificador (*package-private*) | Pode ser acessado por classes do mesmo pacote. |

Exemplo:

```java
public class Conta {
    public String titular;
    private double saldo;

    public void depositar(double valor) {
        saldo += valor;
    }

    public double getSaldo() {
        return saldo;
    }
}
```

Nesse exemplo:
- `titular` possui acesso público.
- `saldo` possui acesso privado.
- `depositar()` e `getSaldo()` são métodos públicos.

**Por que utilizar visibilidade?**

Em vez de acessar diretamente os dados internos de um objeto, é preferível utilizar métodos que controlem esse acesso.

Por exemplo:

```java
pessoa.getCafeDaManha();
```

É diferente de acessar diretamente:

```java
pessoa.cafeDaManha;
```

A primeira forma permite que a própria classe controle como seus dados são consultados.

### 7. Pacotes (Packages)

Os **pacotes** são utilizados para organizar classes e evitar conflitos entre nomes de classes.

Suas principais funções são:

1. Organizar as classes do projeto.
2. Permitir a existência de classes com o mesmo nome em pacotes diferentes.

Um pacote também pode possuir subpacotes, formando uma hierarquia de organização.

Exemplo de estrutura:

```text
pacotePrincipal/
    ClasseExemplo.java

    pacoteInterno/
        OutraClasse.java
```

### 8. Hierarquia e Importação de Pacotes

O nome completo de uma classe pode incluir a hierarquia de pacotes à qual ela pertence.

Exemplo:

```text
pacotePrincipal.pacoteInterno.ClasseExemplo
```

Em Java, os nomes dos pacotes normalmente são escritos em letras minúsculas, enquanto os nomes das classes seguem a convenção PascalCase.

Quando uma classe utiliza outra que está em um pacote diferente, é necessário importá-la, caso não seja utilizado seu nome totalmente qualificado.

Exemplo:

```java
package pacotePrincipal.pacoteInterno;

import pacotePrincipal.ClasseExemplo;

public class OutraClasse {
    ClasseExemplo objeto;
}
```

A declaração `package` identifica o pacote ao qual a classe pertence, enquanto `import` permite utilizar classes de outros pacotes pelo nome simples.

**Observação:** subpacotes são considerados pacotes diferentes. Portanto, a visibilidade *package-private* não permite acesso automático entre um pacote e seus subpacotes.