package aula10_concorrencia_threads;

public class Debito implements Runnable {
    private Conta conta;
    private double valor;

    public Debito(Conta c, double v) {
        this.conta = c;
        this.valor = v;
    }

    @Override
    public void run() {
        conta.debitar(valor);
    }
}
