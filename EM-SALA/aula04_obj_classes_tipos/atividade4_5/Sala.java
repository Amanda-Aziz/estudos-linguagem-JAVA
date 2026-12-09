package aula04_obj_classes_tipos.atividade4_5;
public class Sala{
    private String nome;
    private boolean ocupada;
    private Aluno[] turma; 
    private int diaDeAula;

    //gets e sets
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public boolean isOcupada() {
        return ocupada;
    }
    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
    public Aluno[] getTurma() {
        return turma;
    }
    public void setTurma(Aluno[] turma) {
        this.turma = turma;
    }
    public int getDiaDeAula() {
        return diaDeAula;
    }
    public void setDiaDeAula(int diaDeAula) {
        this.diaDeAula = diaDeAula;
    }

    //CONSTRUTOR
    public Sala(String nome, boolean ocupada) {
        this.nome = nome;
        this.ocupada = ocupada;
        this.turma = new Aluno[10];
        this.diaDeAula = 0;
    }

    public Sala(String nome, boolean ocupada, Aluno[] turma, int diaDeAula) {
        this.nome = nome;
        this.ocupada = ocupada;
        this.turma = turma;
        this.diaDeAula = diaDeAula;
    }

    //metodo
    public void Alternar() {
        ocupada = !ocupada;
    }

}