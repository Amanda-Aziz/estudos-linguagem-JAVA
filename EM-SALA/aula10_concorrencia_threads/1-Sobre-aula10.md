# Aula 10 — Trabalhando com Concorrência/Threads em Java

## 📚 Objetivo

Compreender os conceitos de **concorrência e threads em Java**, aprendendo a executar diferentes tarefas simultaneamente e controlar o acesso a recursos compartilhados.

O conteúdo apresenta a diferença entre execução sequencial e concorrente, os problemas causados pela concorrência e os mecanismos de sincronização disponíveis em Java.

## 1. Execução sequencial

Na programação convencional, os comandos são executados sequencialmente, ou seja, um após o outro.

Exemplo:

```java
Conta c;

c = new Conta("12-3");

c.creditar(100);
c.debitar(80);

System.out.print(c.getSaldo());
```

Nesse caso:

1. É criada uma conta.
2. É realizado um crédito de R$ 100.
3. É realizado um débito de R$ 80.
4. O saldo é apresentado.

O resultado será sempre R$ 20, pois os comandos seguem uma ordem definida.

## 2. Execução concorrente

Na programação concorrente, dois ou mais comandos podem ser executados ao mesmo tempo.

Isso é útil para:

- Permitir que vários usuários utilizem um sistema simultaneamente.
- Aumentar a eficiência de um programa.
- Executar diferentes tarefas sem precisar esperar que uma termine completamente para iniciar outra.

A concorrência pode acontecer de duas formas:

- **Paralelismo:** cada tarefa é executada em um processador diferente.
- **Compartilhamento de tempo:** um processador divide seu tempo entre diferentes tarefas.

### Comandos não são necessariamente atômicos

Uma operação aparentemente simples pode ser executada em várias etapas.

Por exemplo:

```java
saldo = saldo + 5;
```

Pode ser representada por:

```java
double tmp = saldo;
tmp = tmp + 5;
saldo = tmp;
```

Isso significa que, durante uma execução concorrente, outra tarefa pode ser executada entre essas etapas.

Consequentemente, o resultado pode depender da ordem em que as operações acontecem.

## 3. Interferências na execução concorrente

Uma interferência acontece quando a execução de um comando afeta a execução de outro.

Isso ocorre principalmente quando diferentes tarefas compartilham os mesmos recursos, como atributos e variáveis.

### Exemplo: classe Conta

Imagine uma classe que possui os métodos `creditar()` e `debitar()`:

```java
class Conta {
    private double saldo = 0;

    void creditar(double vc) {
        double tmpc = saldo;
        tmpc = tmpc + vc;
        saldo = tmpc;
    }

    void debitar(double vd) {
        double tmpd = saldo;
        tmpd = tmpd - vd;
        saldo = tmpd;
    }
}
```

Se os dois métodos forem executados concorrentemente, suas instruções poderão se intercalar.

Considerando um crédito de R$ 100 e um débito de R$ 80, o resultado esperado seria R$ 20.

Entretanto, dependendo da ordem de execução, podem surgir resultados incorretos, como R$ -80 ou R$ 100.

Esse problema acontece porque as duas operações acessam e modificam o mesmo atributo `saldo`.

### Como evitar interferências?

É necessário:

- Controlar o acesso aos recursos compartilhados.
- Impedir determinadas sequências de execução.
- Sincronizar as tarefas, fazendo com que uma espere pela outra quando necessário.

## 4. Sincronização com synchronized

Java disponibiliza a palavra-chave `synchronized` para controlar o acesso concorrente a métodos e blocos de código.

Quando um método de instância é declarado como `synchronized`, apenas uma thread por vez pode executar um método sincronizado protegido pelo mesmo objeto.

As outras threads precisam esperar pela liberação do bloqueio.

### Exemplo

```java
class Conta {
    private double saldo = 0;

    synchronized void creditar(double vc) {
        double tmpc = saldo;
        tmpc = tmpc + vc;
        saldo = tmpc;
    }

    synchronized void debitar(double vd) {
        double tmpd = saldo;
        tmpd = tmpd - vd;
        saldo = tmpd;
    }
}
```

Agora, os métodos `creditar()` e `debitar()` são sincronizados.

Se uma thread estiver executando um desses métodos, outra thread precisará aguardar para executar um método sincronizado do mesmo objeto.

Com isso, evitamos que as operações de crédito e débito interfiram uma na outra.

### Sincronização utilizando blocos

Também é possível utilizar `synchronized` dentro de um método:

```java
void m() {
    synchronized(this) {
        // Código sincronizado
    }
}
```

Nesse caso, o bloqueio protege somente o trecho delimitado pelas chaves.

O modificador de método:

```java
synchronized void m() {
    // Código
}
```

e o bloco:

```java
synchronized(this) {
    // Código
}
```

utilizam o bloqueio do mesmo objeto (`this`), quando aplicados a um método de instância.

## 5. Criando Threads em Java

Java permite criar threads por meio da classe:

```java
java.lang.Thread
```

Uma thread representa um fluxo de execução que pode executar comandos concorrentemente com outras threads.

Para iniciar uma execução concorrente, precisamos:

1. Criar uma thread.
2. Definir os comandos que serão executados.
3. Iniciar a thread utilizando `start()`.

### Estendendo a classe Thread

Uma maneira de criar threads é desenvolver uma classe que herda de `Thread` e sobrescreve o método `run()`.

Exemplo:

```java
class Credito extends Thread {
    private Conta conta;
    private double val;

    Credito(Conta c, double v) {
        conta = c;
        val = v;
    }

    public void run() {
        conta.creditar(val);
    }
}
```

**Funcionamento:**

- `extends Thread`: indica que a classe herda de Thread.
- `conta`: guarda a conta que será utilizada.
- `val`: armazena o valor do crédito.
- `run()`: contém os comandos que serão executados pela thread.

### Iniciando as Threads

Depois de criar as classes, podemos instanciar e iniciar as threads:

```java
Thread c = new Credito(...);
Thread d = new Debito(...);

c.start();
d.start();
```

O método `start()` inicia uma nova thread e faz com que o método `run()` seja executado nela.

É importante lembrar que chamar `run()` diretamente não inicia uma nova thread: apenas executa o método como uma chamada comum.

### Aguardando o término com join()

O método `join()` permite que uma thread espere a conclusão de outra.

```java
try {
    c.join();
    d.join();
} catch (InterruptedException e) {
    // Tratamento da interrupção
}
```

Nesse exemplo, a execução da thread que chamou `join()` aguarda o término das threads `c` e `d`.

A exceção `InterruptedException` precisa ser tratada ou declarada.

## 6. Implementando Runnable

Outra maneira de trabalhar com threads é implementar a interface `Runnable`.

Essa alternativa é útil quando a classe já precisa herdar de outra classe, pois Java não permite herança múltipla de classes.

### Exemplo

```java
class Debito implements Runnable {
    private Conta conta;
    private double val;

    Debito(Conta c, double v) {
        conta = c;
        val = v;
    }

    public void run() {
        conta.debitar(val);
    }
}
```

A classe implementa `Runnable` e precisa implementar o método `run()`.

Para executar essa tarefa em uma thread, criamos um objeto `Thread` passando a implementação de `Runnable` ao construtor:

```java
Thread c = new Credito(...);

Thread d = new Thread(new Debito(...));

c.start();
d.start();
```

Assim, tanto uma classe que estende `Thread` quanto uma classe que implementa `Runnable` podem ser utilizadas para executar tarefas concorrentemente.

## 7. Sincronização com wait()

Além de `synchronized`, Java disponibiliza o método `wait()` para controlar a comunicação entre threads.

Ele permite que uma thread espere até que determinada condição seja atendida.

### Exemplo: impedindo débitos além do saldo

Imagine que uma conta não permita realizar um débito quando não há saldo suficiente.

Em vez de gerar um erro, podemos fazer a thread esperar até que exista saldo disponível.

```java
class Conta {
    private double saldo = 0;

    synchronized void debitar(double v)
            throws InterruptedException {

        while (saldo < v) {
            wait();
        }

        saldo = saldo - v;
    }
}
```

**Funcionamento:**

1. O método verifica se o saldo é suficiente.
2. Caso não seja, a thread executa `wait()`.
3. A thread fica aguardando uma notificação.
4. Quando for notificada, volta a executar e verifica novamente a condição.
5. Se houver saldo suficiente, o débito é realizado.

O uso de `while` é importante porque uma notificação não garante que a condição necessária para realizar o débito foi satisfeita.

### Características do wait()

- Só pode ser chamado quando a thread possui o bloqueio do monitor do objeto.
- Faz a thread esperar por uma notificação.
- Libera o bloqueio de sincronização enquanto a thread aguarda.
- Quando a thread é notificada, precisa adquirir novamente o bloqueio antes de continuar.

## 8. Sincronização com notify() e notifyAll()

Os métodos `notify()` e `notifyAll()` permitem notificar threads que estão esperando por meio de `wait()`.

### notify()

Acorda uma das threads que estão esperando pelo monitor do objeto.

A escolha de qual thread será acordada é arbitrária.

### notifyAll()

Acorda todas as threads que estão esperando pelo monitor do objeto.

Cada thread precisará disputar novamente o bloqueio para continuar sua execução.

### Exemplo: método creditar()

```java
synchronized void creditar(double v) {
    saldo = saldo + v;

    notifyAll();
}
```

Nesse exemplo:

1. O saldo é aumentado.
2. O método `notifyAll()` notifica as threads que estavam esperando pelo objeto.
3. As threads notificadas poderão tentar continuar a execução.

A notificação não significa que todas as threads continuarão imediatamente. Elas precisam conseguir adquirir o bloqueio e verificar novamente suas condições.

## 9. Problemas da concorrência

Apesar de ser útil, a programação concorrente exige cuidado.

O uso de mecanismos de sincronização pode diminuir a eficiência do sistema e aumentar a complexidade do código.

O material destaca dois problemas importantes:

### Deadlock

Acontece quando duas ou mais threads ficam bloqueadas, esperando umas pelas outras.

Nenhuma consegue continuar a execução.

### Livelock

Acontece quando as threads continuam executando e reagindo umas às outras, mas não conseguem produzir um resultado útil ou perceptível para o usuário.

## 10. Modelos alternativos para concorrência

O material também apresenta outros modelos de execução concorrente:

### Escalonamento não pré-emptivo

A transferência de controle entre tarefas ocorre somente em pontos bem definidos da execução.

### Escalonamento pré-emptivo

A transferência de controle entre tarefas pode ocorrer a qualquer momento.

### Troca de mensagens

É outro modelo de comunicação entre tarefas, apresentado como alternativa para trabalhar com concorrência.

## 11. Resumo dos principais comandos

| Comando | Função |
|---|---|
| `Thread` | Classe utilizada para representar uma thread. |
| `run()` | Define os comandos executados pela thread. |
| `start()` | Inicia uma nova thread. |
| `join()` | Aguarda o término de outra thread. |
| `Runnable` | Interface que permite definir uma tarefa executável por uma thread. |
| `synchronized` | Controla o acesso concorrente a trechos sincronizados. |
| `wait()` | Faz a thread esperar por uma notificação. |
| `notify()` | Notifica uma das threads que está esperando. |
| `notifyAll()` | Notifica todas as threads que estão esperando. |

## 12. Resumo geral

Nesta aula, foram estudados os conceitos fundamentais de concorrência em Java.

Os principais aprendizados foram:

- Diferença entre execução sequencial e concorrente.
- Como tarefas concorrentes podem interferir nos mesmos recursos.
- Como utilizar `synchronized` para controlar o acesso a recursos compartilhados.
- Como criar threads estendendo a classe `Thread`.
- Como implementar a interface `Runnable`.
- Como iniciar threads com `start()` e aguardar sua conclusão com `join()`.
- Como utilizar `wait()`, `notify()` e `notifyAll()` para sincronizar tarefas.
- Diferença entre deadlock e livelock.

**Conclusão:** Threads permitem que diferentes tarefas sejam executadas concorrentemente em Java. Entretanto, é necessário controlar o acesso aos recursos compartilhados e utilizar mecanismos de sincronização para evitar resultados incorretos e problemas durante a execução.