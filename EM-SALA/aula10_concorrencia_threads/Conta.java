package aula10_concorrencia_threads;

public class Conta {
    private String numero;
    private double saldo = 0;

    public Conta(String numero) {
        this.numero = numero;
    }

    public synchronized void creditar(double valor) {
        saldo = saldo + valor;
        System.out.println("Creditado: R$ " + valor + " | Saldo atual: R$ " + saldo);
        notifyAll();
    }

    public synchronized void debitar(double valor) {
        while (saldo < valor) {
            try {
                System.out.println("Saldo insuficiente (" + saldo + ") para debitar " + valor + ". Aguardando...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        saldo = saldo - valor;
        System.out.println("Debitado: R$ " + valor + " | Saldo atual: R$ " + saldo);
    }

    public synchronized double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }
}
