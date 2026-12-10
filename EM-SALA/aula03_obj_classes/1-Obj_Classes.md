# Aula 03 — Orientação a Objetos e Classes (POO)

Esta aula apresenta os fundamentos da Programação Orientada a Objetos (POO), abordando os conceitos de abstração, entidades, classes, objetos, atributos, métodos, instanciação e construtores.

O conteúdo tem como objetivo compreender como representar elementos do mundo real dentro de um programa, organizando os dados e comportamentos em classes e objetos.

## 📚 Conteúdos abordados

### 1. Programação Orientada a Objetos (POO)

A Programação Orientada a Objetos é um paradigma de programação baseado na composição e interação entre unidades de software chamadas objetos.

Diferentemente da programação procedimental, que é direcionada aos dados e processos, a POO busca organizar o programa por meio de objetos que representam elementos do mundo real.

**Características dos paradigmas:**

- **Programação procedimental:** direcionada aos dados e processos, com funcionamento semelhante ao de uma máquina.
- **Programação Orientada a Objetos:** trabalha com dados coesos e integração entre objetos, aproximando a programação do pensamento humano.

**Vantagens da POO:**

- Permite modelar sistemas utilizando conceitos do mundo real.
- Facilita a transição entre as etapas de desenvolvimento por meio da abstração.
- Possui suporte de diversas ferramentas, linguagens, tecnologias, métodos e técnicas.

**Desvantagens da POO:**

- Exige experiência e tempo inicial de aprendizado para ser utilizada corretamente.
- Pode adicionar complexidade desnecessária a sistemas simples.

### 2. Fundamentos da Orientação a Objetos

A POO apresenta quatro fundamentos principais, além do princípio da abstração:

- Abstração;
- Encapsulamento;
- Herança;
- Composição;
- Polimorfismo.

Nesta aula, o foco está principalmente na abstração e na compreensão de classes e objetos.

### 3. Abstração

A abstração consiste na criação de um modelo para representar a realidade, considerando apenas as características essenciais para o desenvolvimento de determinado sistema.

Seu objetivo é concentrar-se nas ideias gerais (**o que**), sem necessariamente considerar todos os detalhes de implementação (**como**).

Para aplicar a abstração, primeiro é necessário identificar as entidades relevantes para o sistema.

**Exemplo: Fórmula de Bhaskara**

A partir da fórmula, podemos identificar duas entidades:

- Delta;
- Raízes.

**Exemplo: Aplicativo de mobilidade**

Foram identificadas entidades concretas e abstratas:

| Entidades concretas | Entidades abstratas |
|---|---|
| Passageiro | Corrida |
| Motorista | Pagamento |
| Carro | Endereços |

As entidades identificadas servem como base para a criação das classes do sistema.

### 4. Classes

Uma **classe** define as características e os atributos de um objeto, funcionando como um modelo ou molde para sua criação.

Ela também pode definir os métodos, que representam os comportamentos que seus objetos poderão executar.

**Exemplo em Java:**

```java
public class Passageiro {

    String nome;
    String telefone;
    double nota;

    void solicitarCorrida() {
        System.out.println("Corrida solicitada!");
    }
}
```

Nesse exemplo:

- `Passageiro`: nome da classe.
- `nome`, `telefone` e `nota`: atributos.
- `solicitarCorrida()`: método da classe.

### 5. Objetos

Os objetos são instâncias de classes, ou seja, são criados a partir dos modelos definidos pelas classes.

Cada objeto possui seus próprios valores para os atributos definidos na classe.

**Exemplo em Java:**

Considerando a classe `Passageiro`:

```java
Passageiro passageiro1 = new Passageiro();
Passageiro passageiro2 = new Passageiro();

passageiro1.nome = "Neto";
passageiro1.telefone = "1234567";
passageiro1.nota = 4.89;

passageiro2.nome = "Julian";
passageiro2.telefone = "987321";
passageiro2.nota = 4.95;
```

Nesse exemplo, foram criados dois objetos a partir da mesma classe, mas cada um possui seus próprios valores.

**Diferença entre classe e objeto:**

- **Classe:** define o modelo, os atributos e os métodos.
- **Objeto:** representa uma instância desse modelo, com seus próprios valores.

### 6. Atributos e métodos

Os atributos e métodos são elementos que compõem uma classe.

**Atributos**

Representam as características e informações armazenadas em um objeto.

Exemplos:
- Nome;
- Telefone;
- Nota;
- Saldo.

**Métodos**

Representam as ações e comportamentos que um objeto pode executar.

Exemplos:
- `solicitarCorrida()`;
- `aceitarCorrida()`.

**Exemplo em Java:**

```java
public class Motorista {

    String nome;
    double saldo;
    double nota;

    void aceitarCorrida() {
        System.out.println(nome + " aceitou a corrida!");
    }
}
```

Nesse exemplo, `nome`, `saldo` e `nota` são atributos, enquanto `aceitarCorrida()` representa um comportamento da classe.

### 7. Construtores e instanciação

O construtor é responsável por inicializar um objeto durante sua criação, atribuindo valores aos atributos da classe.

A instanciação é o processo de criação de um objeto a partir de uma classe.

**Exemplo em Java:**

```java
public class Passageiro {

    String nome;
    String telefone;
    double nota;

    public Passageiro(String nome, String telefone, double nota) {
        this.nome = nome;
        this.telefone = telefone;
        this.nota = nota;
    }
}
```

**Criando objetos utilizando o construtor:**

```java
Passageiro passageiro1 = new Passageiro("Neto", "1234567", 4.89);

Passageiro passageiro2 = new Passageiro("Julian", "987321", 4.95);
```

**Características do construtor:**

- Possui o mesmo nome da classe.
- Não possui tipo de retorno, nem mesmo `void`.
- Pode receber parâmetros.
- É executado durante a criação do objeto.
- É utilizado para inicializar os atributos.

O comando `new` é utilizado para criar uma nova instância da classe.

### 8. Interação entre objetos

Na POO, os objetos podem interagir entre si por meio de seus métodos.

No exemplo do aplicativo de mobilidade, um passageiro solicita uma corrida e um motorista pode aceitá-la.

**Exemplo em Java:**

```java
public class Passageiro {

    String nome;

    public Passageiro(String nome) {
        this.nome = nome;
    }

    void solicitarCorrida() {
        System.out.println(nome + " solicitou uma corrida!");
    }
}
```

```java
public class Motorista {

    String nome;

    public Motorista(String nome) {
        this.nome = nome;
    }

    void aceitarCorrida() {
        System.out.println(nome + " aceitou a corrida!");
    }
}
```

**Classe principal:**

```java
public class Main {

    public static void main(String[] args) {

        Passageiro passageiro = new Passageiro("Neto");
        Motorista motorista = new Motorista("Seu João");

        passageiro.solicitarCorrida();
        motorista.aceitarCorrida();
    }
}
```

**Saída no console:**

```text
Neto solicitou uma corrida!
Seu João aceitou a corrida!
```

Nesse exemplo, foram criados dois objetos de classes diferentes, cada um executando seu próprio método.

### 9. Aplicação prática — Fórmula de Bhaskara

Foi proposta a conversão de um programa tradicional que calcula a fórmula de Bhaskara para uma estrutura orientada a objetos.

A fórmula apresentada é:

\[
x = \frac{-b \pm \sqrt{b^2-4ac}}{2a}
\]

A proposta é identificar as entidades envolvidas e organizar a solução utilizando os conceitos de classes e objetos.

**Exemplo de implementação em Java:**

```java
public class Bhaskara {

    double a;
    double b;
    double c;

    public Bhaskara(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    double calcularDelta() {
        return (b * b) - (4 * a * c);
    }

    void calcularRaizes() {

        double delta = calcularDelta();

        if (delta >= 0 && a != 0) {

            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);

            System.out.println("Raiz 1: " + x1);
            System.out.println("Raiz 2: " + x2);

        } else {
            System.out.println("Não existem raízes reais.");
        }
    }
}
```

**Criando um objeto e executando os métodos:**

```java
public class Main {

    public static void main(String[] args) {

        Bhaskara equacao = new Bhaskara(1, -5, 6);

        equacao.calcularRaizes();
    }
}
```

Nesse exemplo, a classe `Bhaskara` representa a equação, seus atributos armazenam os coeficientes e seus métodos realizam os cálculos.

### 10. Exercício — Distância entre dois pontos

Também foi apresentado um exercício para calcular a distância entre dois pontos no plano cartesiano.

A fórmula utilizada é:

\[
d_{AB} = \sqrt{(x_2-x_1)^2+(y_2-y_1)^2}
\]

**Exemplo de implementação em Java:**

```java
public class Distancia {

    double x1, y1;
    double x2, y2;

    public Distancia(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    double calcularDistancia() {

        return Math.sqrt(
            Math.pow(x2 - x1, 2) +
            Math.pow(y2 - y1, 2)
        );
    }
}
```

**Criando um objeto e calculando a distância:**

```java
public class Main {

    public static void main(String[] args) {

        Distancia pontos = new Distancia(2, 3, 5, 7);

        System.out.println(pontos.calcularDistancia());
    }
}
```

O método `calcularDistancia()` utiliza `Math.sqrt()` para calcular a raiz quadrada e `Math.pow()` para elevar os valores ao quadrado.

---

## 🛠️ Tecnologias e recursos utilizados

- **Linguagem:** Java.
- **Paradigma:** Programação Orientada a Objetos (POO).
- **Classes:** criação de modelos para representar entidades.
- **Objetos:** instanciação de classes utilizando `new`.
- **Atributos:** armazenamento das características dos objetos.
- **Métodos:** definição dos comportamentos dos objetos.
- **Construtores:** inicialização dos atributos durante a criação dos objetos.
- **Biblioteca:** `Math`, utilizada nos cálculos matemáticos.