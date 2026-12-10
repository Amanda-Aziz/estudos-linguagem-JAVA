package aula08_classe_abstrata_interfaces.atividade_8_1;

public class ContaCorrente extends ContaBancaria implements Imprimivel {
    private double taxaDeOperacao;

    public ContaCorrente(int numero, double saldo, double taxaDeOperacao) {
        super(numero, saldo);
        this.taxaDeOperacao = taxaDeOperacao;
    }

    public double getTaxaDeOperacao() {
        return taxaDeOperacao;
    }

    @Override
    public boolean sacar(double valor) {
        double total = valor + taxaDeOperacao;
        if (valor > 0 && saldo >= total) {
            saldo -= total;
            return true;
        }
        System.out.println("Saque negado na Conta Corrente " + numero + ": saldo insuficiente.");
        return false;
    }

    @Override
    public void depositar(double valor) {
        if (valor > taxaDeOperacao) {
            saldo += (valor - taxaDeOperacao);
        } else {
            System.out.println("Deposito insuficiente para cobrir a taxa de operacao.");
        }
    }

    @Override
    public void mostrarDados() {
        System.out.println("=== Conta Corrente ===");
        System.out.println("Numero: " + numero);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Taxa de Operacao: R$ " + taxaDeOperacao);
    }
}
