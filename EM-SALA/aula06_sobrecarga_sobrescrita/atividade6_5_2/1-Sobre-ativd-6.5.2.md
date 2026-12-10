# Aula 06 — Sobrecarga e Sobrescrita (Atividade 6.5.2)

## Organização dos Arquivos

O projeto está localizado no pacote `aula06_sobrecarga_sobrescrita.atividade6_5_2` e possui quatro arquivos Java:

- `Veiculo.java`
- `Carro.java`
- `Aviao.java`
- `Main.java`

---

## 1. Veiculo.java

A classe `Veiculo` representa a estrutura principal dos veículos. Ela contém os atributos e métodos básicos que podem ser utilizados pelas classes `Carro` e `Aviao`, por meio da herança.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `marca` | `String` | Marca do veículo. |
| `estado` | `boolean` | Indica se o veículo está ligado ou desligado. |
| `tanque` | `double` | Quantidade atual de combustível no tanque. |
| `consumo` | `double` | Consumo de combustível utilizado nos cálculos. |
| `velocidadeAtual` | `double` | Velocidade atual do veículo. |
| `litragemTanque` | `double` | Capacidade do tanque de combustível. |
| `velocidadeMaxima` | `double` | Velocidade máxima permitida para o veículo. |

### Construtor

`Veiculo(String marca, boolean estado, double tanque, double consumo, double velocidadeAtual, double litragemTanque, double velocidadeMaxima)`

Recebe os valores iniciais e utiliza `this` para atribuí-los aos atributos correspondentes.

### Getters e Setters

A classe possui métodos para consultar e modificar todos os seus atributos:

- `getMarca()` e `setMarca()`
- `isEstado()` e `setEstado()`
- `getTanque()` e `setTanque()`
- `getConsumo()` e `setConsumo()`
- `getVelocidadeAtual()` e `setVelocidadeAtual()`
- `getLitragemTanque()` e `setLitragemTanque()`
- `getVelocidadeMaxima()` e `setVelocidadeMaxima()`

### Métodos

**`Chavear()`**

Inverte o estado do veículo utilizando o operador lógico `!`. Se estiver ligado, passa a ficar desligado, e vice-versa.

**`Acelerar()`**

Aumenta a velocidade atual em uma unidade, desde que ela seja inferior à velocidade máxima. Também verifica se a velocidade ultrapassou o limite e, caso isso aconteça, ajusta para a velocidade máxima.

**`Frear()`**

Diminui a velocidade atual em uma unidade, desde que ela seja maior que zero. Caso a velocidade fique negativa, seu valor é ajustado para zero.

**`Corrida(double distancia)`**

Calcula o combustível necessário para percorrer uma determinada distância.

- Calcula os litros gastos utilizando a distância e o consumo.
- Verifica se existe combustível suficiente.
- Caso não exista, calcula a distância que ainda poderia ser percorrida, zera a velocidade e a litragem disponível e informa quanto faltou para completar o percurso.
- Caso exista combustível suficiente, subtrai o consumo da litragem e exibe o combustível restante.

---

## 2. Carro.java

A classe `Carro` herda de `Veiculo` utilizando `extends Veiculo`.

Assim, possui os atributos e métodos herdados da classe principal, além de um atributo específico para identificar o veículo.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `placa` | `String` | Placa de identificação do carro. |

### Construtor

`Carro(String marca, boolean estado, double tanque, double consumo, double velocidadeAtual, double litragemTanque, double velocidadeMaxima, String placa)`

Utiliza `super()` para chamar o construtor de `Veiculo`, inicializando os atributos herdados. Em seguida, inicializa o atributo `placa`.

### Getters e Setters

- `getPlaca()`: retorna a placa do carro.
- `setPlaca(String placa)`: modifica a placa do carro.

Os demais atributos são acessados por meio dos getters e setters herdados de `Veiculo`.

### Métodos

**`Acelerar()`**

Aumenta a velocidade atual em 10 unidades. Caso a nova velocidade ultrapasse a velocidade máxima, ela é ajustada para o limite permitido.

**`Frear()`**

Diminui a velocidade atual em 5 unidades. Se o resultado for negativo, a velocidade é ajustada para zero.

**`Chavear()`**

Verifica se o carro está ligado e em movimento.

- Se estiver ligado e com velocidade maior que zero, executa um laço `while` que chama `Frear()` repetidamente até que a velocidade chegue a zero.
- Depois disso, chama `super.Chavear()` para inverter o estado do veículo.

Esse método impede que o carro seja desligado enquanto ainda está em movimento.

**`corrida(double distancia, double gasolinaEspecial)`**

Calcula o combustível necessário para percorrer uma distância utilizando gasolina especial, que reduz o consumo em 50%.

Funcionamento:

1. Verifica se a quantidade de gasolina especial ultrapassa a capacidade do tanque.
2. Armazena o consumo original.
3. Calcula o consumo especial, reduzindo-o pela metade.
4. Calcula a distância que pode ser percorrida com a gasolina especial.
5. Se a gasolina especial for suficiente para completar o percurso, calcula a quantidade utilizada.
6. Caso contrário, calcula a distância restante e o combustível normal necessário.
7. Verifica se existe combustível suficiente e atualiza o tanque.

---

## 3. Aviao.java

A classe `Aviao` também herda de `Veiculo`, utilizando `extends Veiculo`.

Possui os atributos e métodos da classe principal, mas apresenta comportamentos específicos para representar as operações de um avião, incluindo decolagem, voo e pouso.

### Atributos

| Atributo | Tipo | Descrição |
|---|---|---|
| `voando` | `boolean` | Indica se o avião está em voo. |

### Construtor

`Aviao(String marca, boolean estado, double tanque, double consumo, double velocidadeAtual, double litragemTanque, double velocidadeMaxima, boolean voando)`

Utiliza `super()` para inicializar os atributos herdados de `Veiculo` e, em seguida, inicializa o atributo `voando`.

### Getters e Setters

- `isVoando()`: retorna o estado atual do voo.
- `setVoando(boolean voando)`: modifica o estado do voo.

Os demais atributos são acessados pelos métodos herdados de `Veiculo`.

### Métodos

**`Voar()`**

Verifica se a velocidade atual do avião é igual ou superior a 200. Caso a condição seja verdadeira, altera o atributo `voando` para `true` e exibe uma mensagem informando que o avião está voando.

**`Acelerar()`**

Possui dois comportamentos diferentes:

- Se o avião estiver voando, aumenta a velocidade em 20 unidades.
- Se estiver no solo, aumenta a velocidade em 10 unidades, respeitando a velocidade máxima.

**`Frear()`**

Também possui comportamentos diferentes dependendo do estado do voo:

- Se estiver voando, diminui a velocidade em 10 unidades.
- Se a velocidade ficar abaixo de 200, ajusta para 200, altera `voando` para `false` e informa que o avião pousou.
- Se estiver no solo, diminui a velocidade em 5 unidades, sem permitir valores negativos.

**`Chavear()`**

Verifica se a velocidade atual é maior que zero.

- Se estiver em movimento, impede que o avião seja desligado e exibe uma mensagem.
- Se estiver parado, chama `super.Chavear()` para inverter o estado do veículo.

**`Corrida(double distancia)`**

Calcula a quantidade de combustível necessária para percorrer determinada distância.

- Calcula a gasolina necessária utilizando a distância e o consumo.
- Verifica se o combustível disponível é suficiente.
- Caso seja insuficiente, verifica se o avião está voando e, se estiver, realiza um pouso emergencial.
- Zera a velocidade e o combustível.
- Caso exista combustível suficiente, subtrai a quantidade necessária do tanque.

---

## 4. Main.java

A classe `Main` contém o método principal responsável por criar os objetos e executar os testes das funcionalidades de `Carro` e `Aviao`.

### Método principal

**`public static void main(String[] args)`**

O método está dividido em duas partes:

### Testes da classe Carro

É criado um objeto `Carro` com os seguintes dados:

- Marca: Toyota.
- Placa: ABC-1234.
- Tanque: 50 litros.
- Consumo: 10.
- Velocidade inicial: 0.
- Capacidade do tanque: 50 litros.
- Velocidade máxima: 180.

Em seguida, são realizados os seguintes testes:

1. Exibição das informações iniciais do carro.
2. Ligamento do veículo utilizando `Chavear()`.
3. Aceleração duas vezes utilizando `Acelerar()`.
4. Frenagem utilizando `Frear()`.
5. Execução de uma corrida de 100 unidades de distância.
6. Tentativa de desligar o carro utilizando `Chavear()`.

### Testes da classe Aviao

É criado um objeto `Aviao` com os seguintes dados:

- Marca: Boing.
- Tanque: 1000 litros.
- Consumo: 5.
- Velocidade inicial: 0.
- Capacidade do tanque: 1000 litros.
- Velocidade máxima: 900.
- Estado inicial do voo: `false`.

Em seguida, são realizados os seguintes testes:

1. Exibição das informações iniciais do avião.
2. Ligamento utilizando `Chavear()`.
3. Aceleração por meio de um laço `for`, executado 20 vezes.
4. Verificação da velocidade atual.
5. Chamada do método `Voar()` para iniciar o voo.
6. Verificação do estado do voo utilizando `isVoando()`.
7. Aceleração durante o voo.
8. Frenagem durante o voo.
9. Execução de uma corrida de 100 unidades de distância.
10. Exibição do combustível restante.

---

## Relação entre as Classes

A hierarquia de herança utilizada no projeto é:

```text
          Veiculo
          /    \
         /      \
      Carro    Aviao
```

- `Veiculo` contém os atributos e comportamentos comuns aos veículos.
- `Carro` herda de `Veiculo` e adiciona a identificação por placa e comportamentos específicos de um carro.
- `Aviao` herda de `Veiculo` e adiciona o controle do estado de voo e comportamentos específicos de um avião.
- `Main` instancia os objetos e executa os testes das duas classes derivadas.