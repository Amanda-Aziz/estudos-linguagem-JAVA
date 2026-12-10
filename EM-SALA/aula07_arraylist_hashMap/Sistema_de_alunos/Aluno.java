package aula07_arraylist_hashMap.Sistema_de_alunos;

public class Aluno {
    private int matricula;
    private String nome;
    private double nota;

    //gets e sets
    public int getMatricula() {
        return matricula;
    }
    public String getNome() {
        return nome;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }

    //Construtor
    public Aluno(int matricula, String nome, double nota) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota = nota;
    }

    //Método
    @Override
    public String toString() {
        return "Matrícula: " + matricula + " | Nome: " + nome + " | Nota: " + nota;
    }
}
