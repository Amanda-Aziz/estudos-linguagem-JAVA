package aula09_excecoes.atividade_09_1;

public class AcimaDeCemException extends Exception {
    private double somaAnterior;
    private int quantidade;

    public AcimaDeCemException(double somaAnterior, int quantidade) {
        super("A soma ultrapassou 100!");
        this.somaAnterior = somaAnterior;
        this.quantidade = quantidade;
    }

    public double getSomaAnterior() {
        return somaAnterior;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
