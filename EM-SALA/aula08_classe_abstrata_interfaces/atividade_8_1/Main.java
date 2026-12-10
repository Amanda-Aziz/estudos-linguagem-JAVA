package aula08_classe_abstrata_interfaces.atividade_8_1;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(101, 0.0, 2.50);
        ContaPoupanca cp = new ContaPoupanca(202, 0.0, 200.0);

        cc.depositar(500.0);
        cp.depositar(300.0);

        cc.sacar(100.0);
        // Saque maior que o saldo atual na Conta Poupanca (usa o limite)
        cp.sacar(400.0);

        Relatorio relatorio = new Relatorio();
        relatorio.gerarRelatorio(cc);
        relatorio.gerarRelatorio(cp);

        System.out.println("\n--- Testando transferencia e Banco ---");
        cc.transferir(50.0, cp);

        Banco banco = new Banco();
        banco.inserir(cc);
        banco.inserir(cp);
        banco.mostrarDados();
    }
}
