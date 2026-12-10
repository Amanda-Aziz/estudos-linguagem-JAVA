package aula10_concorrencia_threads;

public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta("12-3");

        Thread d = new Thread(new Debito(conta, 80));
        Thread c = new Credito(conta, 100);

        d.start();
        c.start();

        try {
            d.join();
            c.join();
        } catch (InterruptedException e) {
            System.out.println("Execucao interrompida: " + e.getMessage());
        }

        System.out.println("Saldo final da conta " + conta.getNumero() + ": R$ " + conta.getSaldo());
    }
}
