package aula05_heranca;

public class Cliente {
    private String nome;
    private int idade;
    private Conta conta;

    //gets e sets
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public Conta getConta() {
        return conta;
    }
    public void setConta(Conta conta) {
        this.conta = conta;
    }

    //construtor
    public Cliente(String nome, int idade, Conta conta) {
        this.nome = nome;
        this.idade = idade;
        this.conta = conta;
    }
}