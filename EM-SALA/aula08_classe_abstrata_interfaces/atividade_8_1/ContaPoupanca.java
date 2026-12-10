package aula08_classe_abstrata_interfaces.atividade_8_1;

public class ContaPoupanca extends ContaBancaria implements Imprimivel {
    private double limite;

    public ContaPoupanca(int numero, double saldo, double limite) {
        super(numero, saldo);
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && (saldo + limite) >= valor) {
            saldo -= valor;
            return true;
        }
        System.out.println("Saque negado na Conta Poupanca " + numero + ": limite excedido.");
        return false;
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    @Override
    public void mostrarDados() {
        System.out.println("=== Conta Poupanca ===");
        System.out.println("Numero: " + numero);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Limite: R$ " + limite);
    }
}
