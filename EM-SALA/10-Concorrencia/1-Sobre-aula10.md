# Aula 10 - Concorrência em Java

Resumo dos conceitos vistos no PDF de **Trabalhando com Concorrência em Java**:

- **Execução sequencial vs. concorrente**: na execução sequencial, um comando é executado por vez; na concorrente, dois ou mais comandos (threads) executam ao mesmo tempo ou intercalados.
- **Interferências e Race Conditions**: operações como `saldo = saldo + 5` não são atômicas (lê, calcula, grava). Sem controle, threads concorrentes podem gerar resultados inconsistentes.
- **Threads em Java**:
  - Estendendo `Thread` (`class Credito extends Thread`) e sobrescrevendo `run()`.
  - Implementando `Runnable` (`class Debito implements Runnable`) e passando para `new Thread(new Debito(...))`.
  - `start()` inicia a execução da thread; `join()` aguarda o término da thread.
- **Sincronização (`synchronized`)**: apenas uma thread por vez executa métodos/blocos `synchronized` no mesmo objeto.
- **`wait()`, `notify()` e `notifyAll()`**: usados dentro de blocos/métodos `synchronized` para coordenar threads (ex.: `debitar` espera com `wait()` enquanto `saldo < valor`, e `creditar` acorda as threads com `notifyAll()`).
- **Cuidados**: sincronização em excesso reduz eficiência e pode causar **deadlock** ou **livelock**.
