package aula08_classe_abstrata_interfaces.atividade_8_1;

public abstract class ContaBancaria {
    protected int numero;
    protected double saldo;
    
    //Getters
    public int getNumero() {
        return numero;
    }
    public double getSaldo() {
        return saldo;
    }

    // Construtor
    public ContaBancaria(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public abstract boolean sacar(double valor);

    public abstract void depositar(double valor);

    public boolean transferir(double valor, ContaBancaria destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }
}
