package aula08_classe_abstrata_interfaces.atividade_8_1;
import java.util.ArrayList;

public class Banco implements Imprimivel {
    private ArrayList<ContaBancaria> contas;

    public Banco() {
        this.contas = new ArrayList<>();
    }

    public void inserir(ContaBancaria conta) {
        contas.add(conta);
    }

    public void remover(ContaBancaria conta) {
        contas.remove(conta);
    }

    public ContaBancaria procurarConta(int numero) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    @Override
    public void mostrarDados() {
        System.out.println("=== Contas no Banco ===");
        for (ContaBancaria conta : contas) {
            if (conta instanceof Imprimivel) {
                ((Imprimivel) conta).mostrarDados();
            }
        }
    }
    
}
