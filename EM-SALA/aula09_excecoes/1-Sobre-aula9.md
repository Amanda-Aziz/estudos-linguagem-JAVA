# Aula 09 — Tratamento de Exceções em Java

Nesta aula, estudaremos o mecanismo de **tratamento de exceções** em Java, utilizado para lidar com erros e situações inesperadas durante a execução de um programa.

Aprenderemos a declarar, lançar e tratar exceções, além de criar nossas próprias exceções para representar situações específicas de uma aplicação.

---

## 1. Revisão da aula anterior

Na aula anterior, foram estudados:

- Herança;
- Sobrecarga e sobre-escrita;
- Classes abstratas e interfaces.

Nesta aula, utilizaremos esses conhecimentos para desenvolver sistemas mais robustos, capazes de identificar e tratar situações indesejadas.

---

## 2. Por que precisamos tratar exceções?

Considere o sistema bancário desenvolvido anteriormente.

O banco pode possuir até 100 contas e deve permitir:

- Criar uma conta;
- Desativar uma conta;
- Realizar depósitos;
- Realizar saques;
- Consultar contas.

A interação é feita por meio de um terminal de texto.

Entretanto, podem ocorrer situações inesperadas:

- O usuário solicita uma conta que não existe;
- O usuário tenta criar mais de 100 contas;
- O usuário tenta sacar um valor maior que o saldo disponível;
- O usuário informa dados inválidos.

Essas situações precisam ser tratadas para evitar que o sistema apresente comportamentos incorretos ou seja encerrado inesperadamente.

### 2.1. Sistemas robustos

Sistemas robustos devem:

- Fornecer formas eficientes de recuperação de falhas;
- Apresentar mensagens apropriadas de erro;
- Validar os dados recebidos;
- Evitar que situações indesejadas ocorram;
- Garantir a consistência das operações.

O tratamento de exceções é um dos mecanismos utilizados para alcançar esses objetivos.

---

## 3. Possíveis soluções para situações de erro

Considere a classe `Conta`:

```java
class Conta {

    private String numero;
    private double saldo;

    public void debitar(double valor) {
        saldo = saldo - valor;
    }
}
```

O método `debitar()` realiza o desconto diretamente no saldo, sem verificar se existe dinheiro suficiente.

Como evitar débitos acima do limite permitido?

O material apresenta três possíveis soluções.

### 3.1. Solução 1 — Desconsiderar a operação

Uma possibilidade é simplesmente ignorar a operação quando ela não puder ser realizada.

```java
class Conta {

    private String numero;
    private double saldo;

    public void debitar(double valor) {
        if (valor <= saldo) {
            saldo = saldo - valor;
        }
    }
}
```

**Problemas:**

- Quem solicita a operação não sabe se ela foi realizada;
- Nenhuma informação é apresentada ao usuário;
- Não existe uma sinalização clara de que ocorreu um problema.

### 3.2. Solução 2 — Mostrar uma mensagem de erro

Outra possibilidade é apresentar uma mensagem quando a operação não puder ser realizada.

```java
class Conta {

    static final String msgErro = "Saldo Insuficiente!";

    private String numero;
    private double saldo;

    public void debitar(double valor) {
        if (valor <= saldo) {
            saldo = saldo - valor;
        } else {
            System.out.print(msgErro);
        }
    }
}
```

**Problemas:**

- O usuário recebe uma mensagem, mas os métodos que chamam `debitar()` não recebem uma sinalização adequada;
- A classe `Conta` passa a depender diretamente da interface com o usuário;
- A lógica do sistema fica misturada com a apresentação das mensagens.

O ideal é que a responsabilidade pelas mensagens fique na classe responsável pela interação com o usuário, como `Terminal`.

### 3.3. Solução 3 — Retornar um código de erro

Uma terceira alternativa é retornar um valor que indique se a operação foi realizada.

```java
class Conta {

    private String numero;
    private double saldo;

    boolean debitar(double valor) {
        boolean resultado = false;

        if (valor <= saldo) {
            saldo = saldo - valor;
            resultado = true;
        } else {
            resultado = false;
        }

        return resultado;
    }
}
```

**Problemas:**

- Dificulta a definição e a utilização dos métodos;
- A classe que solicita a operação precisa conhecer o significado de cada código;
- A dificuldade aumenta quando o método já precisa retornar algum resultado próprio, além do código de erro.

Essas limitações motivam o uso de exceções.

---

## 4. Exceções

Exceções são o mecanismo utilizado por Java para tratar erros e situações indesejadas que acontecem durante a execução de um programa.

Elas permitem comunicar que uma operação não pôde ser realizada normalmente, transferindo o controle para um trecho de código responsável pelo tratamento.

### 4.1. Exemplos de situações que geram exceções

**Erros de programação:**

- Acesso a uma posição inválida de um array;
- Divisão por zero;
- Invocação de um método utilizando uma referência nula.

**Situações indesejadas:**

- Uma conexão de rede indisponível durante uma comunicação remota;
- Ausência de um arquivo que está sendo procurado no computador.

### 4.2. Características das exceções

Em Java:

- Exceções são declaradas como classes;
- Os objetos de exceção armazenam informações relevantes sobre o erro ocorrido;
- Exceções podem ser declaradas;
- Exceções podem ser lançadas;
- Exceções podem ser tratadas.

---

## 5. Hierarquia das exceções em Java

A classe `Throwable` é a superclasse de todas as exceções e erros que podem ser lançados em Java.

A partir dela, existem duas categorias principais:

- `Exception`;
- `Error`.

### 5.1. Classe Exception

Representa situações que podem ser tratadas pela aplicação.

As exceções que estendem `Exception`, com exceção de `RuntimeException` e suas subclasses, são chamadas de exceções checadas (*checked exceptions*).

Elas devem ser declaradas e tratadas no código.

As exceções criadas pelo próprio programador também devem partir dessa hierarquia.

### 5.2. Classe Error

Representa erros internos relacionados à máquina virtual Java ou ao ambiente de execução.

São situações que normalmente não devem ser tratadas pela aplicação como erros comuns de negócio.

### 5.3. RuntimeException

`RuntimeException` representa erros de programação que podem ocorrer durante a execução do programa.

Suas subclasses não precisam ser declaradas nos métodos.

Exemplos incluem situações como divisão por zero e acesso inválido a posições de arrays.

---

## 6. Exceções não checadas (Unchecked Exceptions)

As exceções não checadas são aquelas que estendem `RuntimeException`.

Normalmente, representam erros de programação.

Características:

- Não precisam ser declaradas na assinatura dos métodos;
- Qualquer método pode gerar esse tipo de exceção, mesmo sem mencioná-la em sua definição;
- Frequentemente indicam situações que deveriam ter sido evitadas durante o desenvolvimento;
- Podem ser capturadas para apresentar mensagens de erro mais compreensíveis ao usuário.

Exemplo:

```java
int resultado = 10 / 0;
```

Essa operação provoca uma exceção porque não é possível realizar uma divisão inteira por zero.

Outro exemplo:

```java
int[] numeros = new int[5];

System.out.println(numeros[10]);
```

O array possui cinco posições, mas o código tenta acessar uma posição inexistente.

---

## 7. Exceções checadas (Checked Exceptions)

As exceções checadas são subclasses de `Exception`, exceto `RuntimeException` e suas subclasses.

Elas devem ser declaradas ou tratadas no código.

São utilizadas principalmente para situações que podem ocorrer durante a execução e que precisam ser previstas pelo programador.

Exemplos:

- Arquivo não encontrado;
- Problemas de comunicação;
- Falhas em operações de entrada e saída.

### 7.1. Criando exceções personalizadas

O programador pode criar suas próprias exceções para representar situações específicas da aplicação.

Elas devem ser subclasses de `java.lang.Exception`.

Criar exceções próprias permite:

- Fornecer informações adicionais sobre o erro;
- Diferenciar os vários tipos de erro;
- Representar situações específicas de uma aplicação;
- Criar exceções relacionadas às regras de negócio.

### 7.2. Estrutura de uma exceção personalizada

```java
class NomeExcecaoException extends Exception {

    public NomeExcecaoException() {
        // Construtor
    }
}
```

Por convenção, recomenda-se que os nomes das exceções criadas pelo programador terminem com `Exception`.

Exemplos:

- `SaldoInsuficienteException`;
- `ObjetoInvalidoException`;
- `ContaInexistenteException`.

### 7.3. Exemplo: SaldoInsuficienteException

Uma exceção pode armazenar informações sobre a situação que provocou o erro.

```java
class SaldoInsuficienteException extends Exception {

    private double saldo;
    private String numero;

    public SaldoInsuficienteException(double saldo, String numero) {
        super("Saldo Insuficiente!");

        this.saldo = saldo;
        this.numero = numero;
    }

    public SaldoInsuficienteException() {
        super("Saldo Insuficiente!");
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }
}
```

Nesse exemplo:

- `extends Exception` indica que a classe é uma exceção checada;
- `super()` chama o construtor da classe `Exception`;
- `saldo` armazena o saldo da conta;
- `numero` armazena o número da conta;
- Os métodos `getSaldo()` e `getNumero()` permitem consultar essas informações.

Assim, a exceção não apresenta apenas uma mensagem: ela também transporta dados importantes sobre o erro.

---

## 8. Declaração e lançamento de exceções

Java utiliza duas palavras-chave importantes para trabalhar com exceções:

- `throws`;
- `throw`.

Embora sejam parecidas, possuem finalidades diferentes.

### 8.1. Palavra-chave throws

A palavra-chave `throws` é utilizada na assinatura de um método para declarar que ele pode lançar determinadas exceções.

Exemplo:

```java
void metodo() throws Excecao1, Excecao2 {
    // Código do método
}
```

Isso informa que o método pode lançar as exceções declaradas.

### 8.2. Palavra-chave throw

A palavra-chave `throw` é utilizada dentro do corpo do método para efetivamente lançar uma exceção.

Exemplo:

```java
throw new SaldoInsuficienteException();
```

Nesse caso, um novo objeto de exceção é criado e lançado.

### 8.3. Diferença entre throw e throws

| Palavra-chave | Finalidade |
|---|---|
| `throw` | Lança uma exceção dentro do método. |
| `throws` | Declara na assinatura do método quais exceções podem ser lançadas. |

### 8.4. Quando uma exceção é lançada?

Uma exceção pode ser lançada quando:

- Um método que lança exceções é chamado;
- O programador identifica uma situação de erro e utiliza `throw`;
- O próprio Java detecta um erro de programação, como o acesso a uma posição inválida de um array;
- Ocorre um erro interno durante a execução do Java.

### 8.5. Propagação de exceções

Quando uma exceção é lançada e não é tratada no método atual, o fluxo de controle passa para o método que o chamou.

Esse processo continua subindo pela sequência de chamadas até que algum método trate a exceção.

Se nenhum método tratar a exceção, o Java assume o controle e encerra a execução do programa.

---

## 9. Exemplo de lançamento de exceções em uma conta

Considere novamente a classe `Conta`.

Agora, em vez de simplesmente ignorar o débito ou apresentar uma mensagem, podemos lançar uma exceção quando o saldo for insuficiente.

```java
class Conta {

    private String numero;
    private double saldo;

    void debitar(double valor) throws SaldoInsuficienteException {

        if (valor <= saldo) {
            saldo = saldo - valor;
        } else {
            SaldoInsuficienteException sie;

            sie = new SaldoInsuficienteException(saldo, numero);

            throw sie;
        }
    }
}
```

Funcionamento:

1. O método recebe o valor que será debitado;
2. Verifica se o valor é menor ou igual ao saldo;
3. Se houver saldo suficiente, realiza o débito;
4. Caso contrário, cria uma exceção;
5. A exceção é lançada utilizando `throw`.

A declaração `throws` informa que o método pode lançar `SaldoInsuficienteException`.

### 9.1. Exceções lançadas indiretamente

Um método também pode chamar outro método que lança uma exceção.

Nesse caso, se a exceção não for tratada, ela deverá ser declarada na assinatura do método que realizou a chamada.

Exemplo:

```java
class Conta {

    void transferir(Conta c, double valor)
            throws SaldoInsuficienteException {

        this.debitar(valor);

        c.creditar(valor);
    }
}
```

O método `transferir()` chama `debitar()`, que pode lançar `SaldoInsuficienteException`.

Por isso, `transferir()` também declara essa exceção utilizando `throws`.

---

## 10. Tratamento de exceções com try-catch

Para tratar exceções, Java utiliza os blocos `try` e `catch`.

- `try`: contém o código que pode provocar uma exceção;
- `catch`: contém o código responsável por tratar a exceção.

### 10.1. Estrutura básica

```java
try {
    // Código que pode lançar exceções
}
catch (Excecao1 e1) {
    // Tratamento da primeira exceção
}
catch (Excecao2 e2) {
    // Tratamento da segunda exceção
}
```

Quando uma exceção é lançada dentro do bloco `try`, a execução normal desse bloco é interrompida e o Java procura um bloco `catch` compatível com o tipo da exceção.

### 10.2. Exemplo no sistema bancário

Considere uma classe `Banco` que possui um método para realizar débitos:

```java
class Banco {

    void debitar(String numero, double valor)
            throws SaldoInsuficienteException,
                   ContaInexistenteException {

        Conta c = contas[numero];

        c.debitar(valor);
    }
}
```

O método pode lançar duas exceções:

- `SaldoInsuficienteException`: quando não existe saldo suficiente;
- `ContaInexistenteException`: quando a conta solicitada não existe.

A classe responsável pela interação com o usuário poderá tratar essas situações.

### 10.3. Tratamento na classe Terminal

```java
public static void main(String args[]) {

    try {
        banco.debitar(numConta, valor);

        System.out.println("Débito efetuado");

    } catch (SaldoInsuficienteException sie) {

        System.out.println(sie.getMessage());

        System.out.print("Conta/saldo: ");

        System.out.print(
            sie.getNumero() + "/" + sie.getSaldo()
        );

    } catch (ContaInexistenteException cie) {

        System.out.print(cie.getMessage());

    } catch (Exception e) {

        System.out.print(e.getMessage());
    }
}
```

Nesse exemplo:

- O bloco `try` tenta realizar o débito;
- O primeiro `catch` trata a falta de saldo;
- O segundo `catch` trata a inexistência da conta;
- O último `catch` trata outras exceções compatíveis com `Exception`.

O método `getMessage()` recupera a mensagem associada à exceção.

### 10.4. Ordem dos blocos catch

A ordem dos blocos `catch` é importante.

Regras:

1. O bloco `try` termina normalmente ou assim que uma exceção é lançada;
2. O primeiro `catch` compatível com o tipo da exceção é executado;
3. Depois da execução do `catch`, o fluxo continua após os blocos de tratamento;
4. Exceções mais específicas devem ser capturadas antes das mais genéricas;
5. Se nenhum `catch` for compatível, a exceção é propagada para o método que chamou o método atual.

Exemplo de ordem correta:

```java
try {
    // Código
}
catch (SaldoInsuficienteException e) {
    // Exceção específica
}
catch (ContaInexistenteException e) {
    // Outra exceção específica
}
catch (Exception e) {
    // Exceção mais genérica
}
```

Não se deve colocar `catch (Exception e)` antes de exceções mais específicas, pois ele poderia capturá-las primeiro, tornando os blocos posteriores inalcançáveis.

---

## 11. Usando finally

Além de `try` e `catch`, Java oferece o bloco `finally`.

O bloco `finally` é utilizado para executar um trecho de código independentemente de uma exceção ter sido lançada ou não.

### 11.1. Estrutura

```java
try {
    // Código que pode lançar exceções
}
catch (Excecao e) {
    // Tratamento da exceção
}
finally {
    // Código executado ao final
}
```

O `finally` é frequentemente utilizado em operações que precisam realizar uma ação de encerramento, como liberar recursos.

### 11.2. Exemplo no sistema bancário

```java
public static void main(String args[]) {

    try {
        contas.debitar("123-4", 90.00);

        System.out.println("Débito efetuado");

    } catch (SaldoInsuficienteException e) {

        System.out.println(e.getMessage());

        System.out.print("Conta/saldo: ");

        System.out.print(
            e.getNumero() + "/" + e.getSaldo()
        );

    } catch (ContaInexistenteException e) {

        System.out.print(e.getMessage());

    } finally {

        System.out.println("Obrigado, volte sempre!");
    }
}
```

Mesmo que ocorra uma exceção durante o débito, a mensagem do bloco `finally` será executada ao final do processamento.

O material destaca a utilização de `finally` em situações como o tratamento de arquivos.

---

## 12. Exceções e redefinição de métodos

Quando um método é redefinido em uma subclasse, existem regras específicas para a declaração de exceções.

O método redefinido:

- Não pode declarar exceções checadas que não sejam as mesmas ou subclasses das exceções declaradas no método original;
- Pode declarar um número menor de exceções;
- Pode declarar um número maior de exceções, desde que respeite a regra de compatibilidade com o método original.

Essa regra mantém a compatibilidade entre a superclasse e suas subclasses, evitando que uma redefinição amplie indevidamente as exceções checadas que podem ser lançadas.

---

## 13. Exercícios propostos na aula

O PDF apresenta duas atividades para praticar o tratamento de exceções.

### Exercício 1 — Preenchimento de um vetor

Escreva um programa para preencher um vetor de inteiros com 10 posições.

O usuário deverá informar:

- Os valores que deseja inserir;
- As respectivas posições do array.

O programa deverá tratar as seguintes exceções:

**ArrayIndexOutOfBoundsException**

Deve ser tratada quando o usuário informar uma posição inexistente no vetor.

**NumberFormatException**

Deve ser tratada quando o valor informado não for um número válido.

### Exercício 2 — Soma de números até 100

Crie um programa que receba `n` números e some esses valores enquanto a soma não ultrapassar 100.

O programa deverá:

- Imprimir o valor acumulado antes de ultrapassar 100;
- Informar quantos números foram somados;
- Calcular e apresentar a média dos números somados.

Regras:

1. Utilize tratamento de exceções para lidar com a entrada de dados;
2. Quando a soma ultrapassar 100, o programa deverá gerar uma exceção personalizada chamada `AcimaDeCemException`;
3. Lance essa exceção utilizando `throw` e declare-a com `throws`.

---

## 14. Revisão geral

### Exceções

- São mecanismos utilizados para tratar erros e situações indesejadas;
- São representadas por classes;
- Seus objetos armazenam informações sobre o erro;
- Podem ser declaradas, lançadas e tratadas.

### Tipos de exceções

| Tipo | Características |
|---|---|
| Checked Exceptions | Devem ser declaradas ou tratadas no código. |
| Unchecked Exceptions | Estendem `RuntimeException` e não precisam ser declaradas. |
| Error | Representa erros internos relacionados à máquina virtual ou ao ambiente de execução. |

### Exceções personalizadas

- São criadas pelo programador;
- Devem estender `Exception` quando forem checadas;
- Podem armazenar informações adicionais;
- Permitem representar situações específicas da aplicação.

### Principais comandos

| Comando | Função |
|---|---|
| `throw` | Lança uma exceção. |
| `throws` | Declara exceções que podem ser lançadas por um método. |
| `try` | Delimita o código que pode gerar exceções. |
| `catch` | Captura e trata uma exceção. |
| `finally` | Executa um bloco de código ao final do tratamento. |

### Ideia central da aula

O tratamento de exceções permite desenvolver programas mais robustos e organizados, separando a lógica das operações do tratamento de situações inesperadas.

Em vez de simplesmente ignorar erros ou misturar mensagens com a lógica do sistema, Java permite lançar exceções, transportar informações sobre o problema e tratar cada situação no local apropriado.