# Simulado 1GQ – Programação Orientada a Objetos em Java

**UNICAP – Curso de Ciências da Computação (C3)**

## Sobre o projeto

Este projeto foi desenvolvido como resolução do Simulado 1GQ, utilizando a linguagem Java e os conceitos de Programação Orientada a Objetos (POO).

O simulado apresenta um cenário de um jogo de **Tower Defense**, no qual existem torres responsáveis por atacar inimigos que estão dentro do seu alcance.

O objetivo é desenvolver classes que representem os inimigos e as torres, aplicando conceitos como encapsulamento, construtores, herança, sobrescrita e sobrecarga de métodos.

## Questões do simulado

### Questão 1 – Classe Torre

Criar a classe `Torre`, contendo os seguintes atributos:

- `codigo`: código de identificação da torre.
- `nome`: nome da torre.
- `danoBase`: dano padrão causado pela torre.
- `inimigosAlcancados`: lista de inimigos que estão dentro do alcance.
- `ativa`: indica se a torre está ativa.

Também foi implementado o método `atacar()`, responsável por percorrer a lista de inimigos e diminuir a vida de cada um de acordo com o dano-base.

Após o ataque, a situação de cada inimigo é atualizada:

- Vida maior que 50: Resistente.
- Vida maior que 0 e menor ou igual a 50: Ferido.
- Vida menor ou igual a 0: Eliminado.

### Questão 2 – Classe Inimigo

Criar a classe `Inimigo`, com os seguintes atributos:

- `nome`: nome do inimigo.
- `vida`: quantidade de vida do inimigo.
- `situacao`: estado atual do inimigo.
- `recompensa`: valor recebido ao eliminar o inimigo.

Essa classe representa os inimigos que serão atacados pelas torres. Possui construtor e métodos getters e setters para acessar e modificar seus atributos.

### Questão 3 – Classe TorreElite

Criar a classe `TorreElite`, que herda da classe `Torre` utilizando `extends`.

Além dos atributos herdados, possui o atributo:

- `danoCritico`: dano especial utilizado contra inimigos feridos.

O método `atacar()` foi sobrescrito utilizando `@Override`, implementando uma mecânica diferente:

- Inimigos resistentes recebem o dano-base.
- Inimigos feridos recebem o dano crítico.
- Inimigos eliminados não recebem novos ataques.

Depois de cada ataque, a situação do inimigo é atualizada. O método retorna a quantidade de inimigos eliminados.

### Questão 4 – Sobrecarga do método atacar()

Foi implementada uma segunda versão do método `atacar()`, recebendo como parâmetro um `ArrayList<Boolean>` chamado `buffs`.

Cada posição da lista corresponde à posição do inimigo na lista de inimigos alcançados.

Regras:

- Se o valor for `true`, o dano daquele inimigo aumenta em 10.
- Se o valor for `false`, o dano permanece normal.
- Inimigos já eliminados não sofrem alterações.

O restante da mecânica segue as regras de ataque da classe `TorreElite`.

Essa questão utiliza o conceito de **sobrecarga de métodos**, pois existem duas versões do método `atacar()`, com parâmetros diferentes.

## Explicação das classes

### Inimigo.java

É a classe responsável por representar cada inimigo do jogo.

Ela armazena as informações individuais de cada inimigo, como nome, vida, situação e recompensa.

Os getters permitem consultar os atributos, enquanto os setters permitem modificá-los durante a execução do programa.

### Torre.java

É a classe que representa uma torre comum.

Ela possui uma lista de inimigos alcançados e um método responsável por atacar todos os inimigos dessa lista.

Durante o ataque, a vida dos inimigos é reduzida e sua situação é atualizada conforme as regras estabelecidas no simulado.

### TorreElite.java

É uma especialização da classe `Torre`, utilizando herança.

Ela reaproveita os atributos e comportamentos da classe principal por meio de `extends` e `super()`.

Sua principal diferença é possuir um dano crítico e uma mecânica própria de ataque.

Também contém duas versões do método `atacar()`:

- `atacar()`: realiza ataques utilizando a mecânica especial da torre elite.
- `atacar(ArrayList<Boolean> buffs)`: realiza os ataques considerando os bônus de dano.

Além disso, possui métodos auxiliares para atualizar a situação dos inimigos e contar os eliminados.

### Main.java

É a classe principal utilizada para executar e testar o programa.

Nela são criados os inimigos, adicionados à lista, criada uma torre elite e configurada uma lista de buffs.

Depois, o método de ataque é executado e os resultados são apresentados no console, permitindo verificar a vida e a situação de cada inimigo.

## Conceitos de Java utilizados

| Conceito | Aplicação no projeto |
|---|---|
| Classes e objetos | Representação das torres e inimigos |
| Encapsulamento | Atributos privados (`private`) |
| Construtores | Inicialização dos objetos |
| Getters e Setters | Consulta e alteração dos atributos |
| ArrayList | Armazenamento dos inimigos e buffs |
| Herança | `TorreElite extends Torre` |
| Sobrescrita | `@Override` no método `atacar()` |
| Sobrecarga | Duas versões do método `atacar()` |
| Estruturas condicionais | Verificação da vida e situação |
| Laços de repetição | Percorrer as listas de inimigos |
| `super()` | Chamada ao construtor da classe pai |
| `continue` | Ignorar inimigos já eliminados |

## Estrutura do projeto

```text
SIMULADOS/
│
├── TorresJogo/
│   ├── 1-sobre_torr.md
│   ├── Inimigo.java
│   ├── Torre.java
│   ├── TorreElite.java
│   └── Main.java
│
└── README.md
```