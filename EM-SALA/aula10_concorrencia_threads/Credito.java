package aula10_concorrencia_threads;

public class Credito extends Thread {
    private Conta conta;
    private double valor;

    public Credito(Conta c, double v) {
        this.conta = c;
        this.valor = v;
    }

    @Override
    public void run() {
        conta.creditar(valor);
    }
}
