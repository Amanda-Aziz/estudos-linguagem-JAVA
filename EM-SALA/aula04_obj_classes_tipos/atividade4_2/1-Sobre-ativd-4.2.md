# Atividade 4.2 — Sistema de Controle de Aula em Java

Esta atividade consiste na implementação de um sistema simples de controle de aulas utilizando Programação Orientada a Objetos (POO) em Java. O programa simula uma sala de aula, contendo alunos e um professor, permitindo iniciar e finalizar aulas e registrar a presença dos estudantes.

O projeto é dividido em quatro classes: `Aluno`, `Professor`, `Sala` e `Main`.

## 📚 Conteúdos abordados

### 1. Organização do projeto

Todas as classes pertencem ao mesmo pacote:

```java
package aula04_obj_classes_tipos.atividade4_2;
```

O pacote serve para organizar as classes do projeto e facilitar sua utilização.

A estrutura é composta por:

| Classe | Responsabilidade |
|---|---|
| `Aluno` | Armazena os dados dos alunos e suas presenças. |
| `Professor` | Controla o início e o término das aulas e realiza as chamadas. |
| `Sala` | Armazena as informações da sala, a turma e o dia da aula. |
| `Main` | Executa o programa e cria os objetos necessários. |

### 2. Classe Aluno

A classe `Aluno` representa um estudante e armazena suas informações pessoais e seu histórico de presença.

#### 2.1. Atributos

```java
private String nome;
private int idade;
private int matricula;
private Boolean[] presenca;
```

Cada atributo representa uma informação do aluno:

- `nome`: armazena o nome do estudante.
- `idade`: armazena sua idade.
- `matricula`: identifica o aluno por meio de um número.
- `presenca`: vetor que armazena a presença ou ausência do aluno em cada dia de aula.

O vetor `Boolean[] presenca` utiliza valores `true` e `false` para representar a presença e a ausência. Como é do tipo `Boolean`, também pode armazenar `null`, indicando que ainda não existe um registro naquele dia.

**Por que utilizar um vetor?**

Cada posição representa um dia de aula. Como o sistema trabalha com até 10 dias, o vetor de presença também terá 10 posições.

Exemplo:

```java
Boolean[] presenca = {
    true, false, true, null, null,
    null, null, null, null, null
};
```

Nesse exemplo:
- Dia 0: presente.
- Dia 1: ausente.
- Dia 2: presente.
- Dias seguintes: ainda sem registro.

#### 2.2. Getters e Setters

Os métodos getters e setters permitem consultar e modificar os atributos privados de uma classe.

Exemplo:

```java
public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}
```

- `getNome()`: retorna o nome do aluno.
- `setNome()`: modifica o nome do aluno.

O mesmo padrão é utilizado para idade, matrícula e presença.

**O que significa `this`?**

A palavra-chave `this` faz referência ao próprio objeto.

```java
this.nome = nome;
```

Nesse caso:
- `this.nome` representa o atributo da classe.
- `nome` representa o parâmetro recebido pelo método.

Assim, o valor recebido é armazenado no atributo do objeto.

#### 2.3. Construtor

O construtor é responsável por inicializar um objeto no momento de sua criação.

```java
public Aluno(String nome, int idade, int matricula) {
    this.nome = nome;
    this.idade = idade;
    this.matricula = matricula;
    this.presenca = null;
}
```

Ao criar um aluno, são informados nome, idade e matrícula.

O atributo `presenca` começa com `null`, pois o histórico ainda não foi criado.

Exemplo de criação:

```java
Aluno aluno1 = new Aluno("Amanda", 20, 1001);
```

### 3. Classe Sala

A classe `Sala` representa o ambiente onde as aulas acontecem. Ela armazena informações sobre a sala, seu estado de ocupação, os alunos e o dia atual da aula.

#### 3.1. Atributos

```java
private String nome;
private boolean ocupada;
private Aluno[] turma;
private int diaDeAula;
```

- `nome`: identifica a sala.
- `ocupada`: informa se a sala está ocupada ou livre.
- `turma`: vetor que armazena os objetos da classe `Aluno`.
- `diaDeAula`: controla o dia atual da aula.

**Entendendo o vetor de objetos:**

```java
private Aluno[] turma;
```

Diferentemente de um vetor que armazena números ou textos, esse vetor armazena referências para objetos da classe `Aluno`.

Isso permite que uma única sala tenha vários alunos associados a ela.

#### 3.2. Construtores

A classe possui dois construtores, caracterizando a **sobrecarga de construtores** (*constructor overloading*).

O primeiro recebe apenas o nome e o estado de ocupação:

```java
public Sala(String nome, boolean ocupada) {
    this.nome = nome;
    this.ocupada = ocupada;
    this.turma = new Aluno[10];
    this.diaDeAula = 0;
}
```

Nesse construtor:
- A turma é criada com espaço para 10 alunos.
- O dia da aula começa em 0.

O segundo construtor recebe também a turma e o dia da aula:

```java
public Sala(String nome, boolean ocupada,
            Aluno[] turma, int diaDeAula) {
    this.nome = nome;
    this.ocupada = ocupada;
    this.turma = turma;
    this.diaDeAula = diaDeAula;
}
```

A diferença é que, nesse caso, a turma e o dia são recebidos como parâmetros, em vez de serem inicializados automaticamente.

#### 3.3. Método Alternar()

Esse método modifica o estado de ocupação da sala:

```java
public void Alternar() {
    ocupada = !ocupada;
}
```

O operador `!` representa a negação lógica.

Isso significa que:
- Se `ocupada` for `false`, passa a ser `true`.
- Se `ocupada` for `true`, passa a ser `false`.

Assim, o mesmo método pode ser utilizado tanto para ocupar quanto para liberar a sala.

### 4. Classe Professor

A classe `Professor` representa o responsável por conduzir as aulas e controlar a frequência dos alunos.

#### 4.1. Atributos

```java
private String nome;
private int idade;
private int matricula;
private Sala sala;
```

Os três primeiros atributos armazenam as informações pessoais do professor.

O atributo `sala` é diferente dos demais:

```java
private Sala sala;
```

Ele é uma referência para um objeto da classe `Sala`.

Isso significa que o professor possui uma associação com uma sala, podendo acessar seus métodos e atributos públicos por meio dos getters e setters.

#### 4.2. Construtor

```java
public Professor(String nome, int idade,
                 int matricula, Sala sala) {
    this.nome = nome;
    this.idade = idade;
    this.matricula = matricula;
    this.sala = sala;
}
```

O construtor inicializa os dados do professor e associa o objeto a uma sala.

#### 4.3. Método IniciarAula()

Esse método verifica se a sala está livre antes de iniciar uma aula.

```java
public void IniciarAula() {
    if (!sala.isOcupada()) {
        System.out.println(
            "A aula está acontecendo com o professor "
            + nome + ", matrícula " + matricula
        );

        sala.Alternar();
    } else {
        System.out.println("A sala está ocupada.");
    }
}
```

Funcionamento:

1. O professor verifica se a sala está ocupada.
2. Se `ocupada` for `false`, significa que a sala está livre.
3. A aula é iniciada e uma mensagem é exibida.
4. O método `Alternar()` modifica o estado da sala para ocupada.
5. Se a sala já estiver ocupada, a aula não é iniciada.

**Importante:** o método `!sala.isOcupada()` significa que a condição será verdadeira quando a sala NÃO estiver ocupada.

#### 4.4. Método Chamada()

Esse é o método responsável por registrar a presença dos alunos em determinado dia de aula.

```java
public void Chamada(boolean[] chamada) {
    if (!sala.isOcupada()) {
        System.out.println("Não existe aula acontecendo.");
        return;
    }

    int dia = sala.getDiaDeAula();

    if (dia >= 10) {
        System.out.println(
            "Não há mais dias de aula disponíveis."
        );
        return;
    }

    Aluno[] turma = sala.getTurma();

    for (int i = 0; i < 10; i++) {
        if (turma[i] != null) {
            if (turma[i].getPresenca() == null) {
                turma[i].setPresenca(new Boolean[10]);
            }

            turma[i].getPresenca()[dia] = chamada[i];
        }
    }

    System.out.println(
        "Chamada realizada no dia " + dia + "."
    );
}
```

O método recebe um vetor `boolean[] chamada`, que informa quais alunos estão presentes ou ausentes.

Exemplo:

```java
boolean[] chamada = {
    true, false, true, false, false,
    false, false, false, false, false
};
```

Nesse exemplo:
- Posição 0: aluno presente.
- Posição 1: aluno ausente.
- Posição 2: aluno presente.

**Funcionamento passo a passo:**

1. **Verifica se existe uma aula acontecendo:** se a sala estiver livre, a chamada não poderá ser realizada.
2. **Obtém o dia atual:** utiliza `sala.getDiaDeAula()` para descobrir em qual posição do histórico a presença será armazenada.
3. **Verifica o limite de dias:** se o dia for maior ou igual a 10, o método encerra a execução.
4. **Obtém a turma:** utiliza `sala.getTurma()` para acessar o vetor de alunos.
5. **Percorre os alunos:** o `for` percorre as 10 posições da turma.
6. **Verifica se existe um aluno:** a condição `turma[i] != null` evita tentar acessar uma posição vazia.
7. **Cria o histórico de presença:** se o aluno ainda não possui um vetor de presença, é criado um vetor com 10 posições.
8. **Registra a presença:** o valor recebido em `chamada[i]` é armazenado na posição correspondente ao dia atual.

A linha mais importante é:

```java
turma[i].getPresenca()[dia] = chamada[i];
```

Ela acessa o vetor de presença do aluno e registra o valor recebido para o dia atual.

**Exemplo visual do registro:**

Considerando três alunos e a chamada:

```java
boolean[] chamada = {
    true, false, true
};
```

No primeiro dia, considerando que ele corresponde à posição `0`, o resultado será:

| Aluno | Posição na turma | Presença no dia 0 |
|---|---:|---|
| Amanda | 0 | `true` |
| Pedro | 1 | `false` |
| Kawan | 2 | `true` |

Os outros dias permanecem sem registro até que novas chamadas sejam realizadas.

#### 4.5. Método TerminarAula()

Esse método finaliza a aula e atualiza o dia da próxima aula.

```java
public void TerminarAula() {
    if (!sala.isOcupada()) {
        System.out.println("Não existe aula nela.");
    } else {
        System.out.println(
            "Aula finalizada pelo professor "
            + nome + ", matrícula " + matricula
        );

        sala.Alternar();

        sala.setDiaDeAula(
            sala.getDiaDeAula() + 1
        );
    }
}
```

Funcionamento:

1. Verifica se a sala está ocupada.
2. Se estiver livre, informa que não existe aula acontecendo.
3. Se estiver ocupada, exibe a mensagem de finalização.
4. Utiliza `Alternar()` para liberar a sala.
5. Incrementa o dia da aula em uma unidade.

A expressão:

```java
sala.setDiaDeAula(sala.getDiaDeAula() + 1);
```

Significa:
- Obtém o dia atual.
- Soma 1 ao valor.
- Armazena o novo dia na sala.

Por exemplo, se o dia atual for `0`, após finalizar a aula ele passa a ser `1`.

### 5. Classe Main

A classe `Main` contém o método principal do programa:

```java
public static void main(String[] args)
```

É nela que os objetos são criados e os métodos das outras classes são executados.

#### 5.1. Criação dos alunos

```java
Aluno aluno1 = new Aluno("Amanda", 20, 1001);
Aluno aluno2 = new Aluno("Pedro", 21, 1002);
Aluno aluno3 = new Aluno("Kawan", 22, 1003);
```

São criados três objetos da classe `Aluno`, cada um com seu próprio nome, idade e matrícula.

#### 5.2. Criação da sala

```java
Sala sala = new Sala("Sala 101", false);
```

É criado um objeto da classe `Sala`.

O valor `false` indica que a sala começa livre.

Como foi utilizado o primeiro construtor, o vetor da turma é inicializado com 10 posições e o dia da aula começa em 0.

#### 5.3. Adicionando alunos à turma

```java
Aluno[] turma = sala.getTurma();

turma[0] = aluno1;
turma[1] = aluno2;
turma[2] = aluno3;
```

Primeiro, o programa obtém o vetor de alunos que pertence à sala.

Depois, os objetos criados anteriormente são armazenados nas três primeiras posições.

O resultado é:

| Posição | Aluno |
|---:|---|
| 0 | Amanda |
| 1 | Pedro |
| 2 | Kawan |
| 3 a 9 | `null` |

Isso acontece porque a turma possui 10 posições, mas apenas três foram preenchidas.

#### 5.4. Criação do professor

```java
Professor professor = new Professor(
    "Jheymesson", 40, 5001, sala
);
```

O professor é criado e recebe o objeto `sala` como parâmetro.

Assim, ele passa a ter acesso à sala associada.

#### 5.5. Execução da aula

```java
professor.IniciarAula();

boolean[] chamada = {
    true, false, true, false, false,
    false, false, false, false, false
};

professor.Chamada(chamada);

professor.TerminarAula();

System.out.println(
    "Próximo dia de aula: " + sala.getDiaDeAula()
);
```

Nessa parte, os métodos são executados na seguinte ordem:

1. `IniciarAula()`: verifica se a sala está livre e inicia a aula.
2. Criação do vetor `chamada`: define quais alunos estão presentes.
3. `Chamada(chamada)`: registra a frequência dos alunos.
4. `TerminarAula()`: encerra a aula, libera a sala e incrementa o dia.
5. `getDiaDeAula()`: consulta o dia atualizado.

## 6. Relação entre as classes

Uma parte importante da atividade é entender como as quatro classes trabalham juntas.

A relação pode ser representada da seguinte maneira:

```text
                 Professor
                     |
                     | possui uma referência para
                     v
                    Sala
                     |
                     | armazena
                     v
                  Aluno[]
                     |
                     | contém vários
                     v
                   Aluno
                     |
                     | possui
                     v
                 Boolean[]
                  presenca
```

Explicando as relações:

- **Professor e Sala:** o professor possui uma referência para a sala em que ministra as aulas.
- **Sala e Aluno:** a sala armazena um vetor com os alunos da turma.
- **Aluno e Presença:** cada aluno possui seu próprio vetor para registrar a frequência.

Dessa forma, o professor consegue acessar a sala, a sala consegue acessar os alunos e cada aluno armazena seu próprio histórico de presença.

## 7. Fluxo de execução do programa

O funcionamento completo pode ser resumido nesta sequência:

```text
1. Criar os alunos
        |
        v
2. Criar a sala
        |
        v
3. Adicionar os alunos à turma
        |
        v
4. Criar o professor
        |
        v
5. Iniciar a aula
        |
        v
6. Criar o vetor de chamada
        |
        v
7. Registrar as presenças
        |
        v
8. Finalizar a aula
        |
        v
9. Liberar a sala
        |
        v
10. Incrementar o dia da aula
```

### 8. Resultado esperado

Considerando os dados utilizados na classe `Main`, a saída será semelhante a:

```text
A aula está acontecendo com o professor Jheymesson, matrícula 5001
Chamada realizada no dia 0.
Aula finalizada pelo professor Jheymesson, matrícula 5001
Próximo dia de aula: 1
```

Isso acontece porque:
- A sala começa livre.
- O professor consegue iniciar a aula.
- A chamada é registrada no dia 0.
- A aula é finalizada.
- A sala volta a ficar livre.
- O contador de dias passa de 0 para 1.

## 9. Conceitos de POO utilizados na atividade

| Conceito | Aplicação no projeto |
|---|---|
| Classes | `Aluno`, `Professor` e `Sala` definem estruturas para os objetos. |
| Objetos | `aluno1`, `sala` e `professor` são exemplos de objetos criados. |
| Atributos | Armazenam informações como nome, idade, matrícula e ocupação. |
| Métodos | Executam ações como iniciar aula, realizar chamada e finalizar aula. |
| Construtores | Inicializam os objetos durante sua criação. |
| Encapsulamento | Os atributos são privados e acessados por getters e setters. |
| Vetores | Armazenam os alunos da turma e as presenças de cada estudante. |
| Associação entre classes | O professor possui uma sala, e a sala possui uma turma de alunos. |
| Sobrecarga de construtores | A classe `Sala` possui duas formas de inicializar seus objetos. |
| Referência a objetos | Atributos como `Sala sala` e `Aluno[] turma` armazenam referências a objetos. |