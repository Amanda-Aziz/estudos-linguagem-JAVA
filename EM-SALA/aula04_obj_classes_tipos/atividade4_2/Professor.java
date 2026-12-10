package aula04_obj_classes_tipos.atividade4_2;
public class Professor {
    private String nome;
    private int idade;
    private int matricula;
    private Sala sala;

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
    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public Sala getSala() {
        return sala;
    }
    public void setSala(Sala sala) {
        this.sala = sala;
    }

    //CONSTRUTOR
    public Professor(String nome, int idade, int matricula, Sala sala) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.sala = sala;
    }

    //--------------------------------------------------------- METODOS

    public void IniciarAula() {
        if (!sala.isOcupada()) { //verifica se a sala está ocupada, se não estiver, ele inicia a aula
            System.out.println("A aula está acontecendo com o professor "+ nome +", matrícula " + matricula); 
            sala.Alternar(); // então ele inverte o estado da sala, A aula começou → a sala fica ocupada.
        } else { //se a sala já estiver ocupada
            System.out.println("A sala está ocupada.");
        }
    }

    public void Chamada(boolean[] chamada) {
        
        if (!sala.isOcupada()) {//verifica se a sala está ocupada, se não estiver, ele não pode fazer a chamada
            System.out.println("Não há aula acontecendo.");
            return;
        }

        int dia = sala.getDiaDeAula(); //Pega o dia que está guardado na Sala.

        if (dia >= 10) {
            System.out.println("Não há mais dias de aula disponíveis.");
            return;
        }

        //Sala.java -> Aluno[] turma 
        Aluno[] turma = sala.getTurma(); //Aqui você pega o vetor de alunos que está dentro da sala

        for (int i = 0; i < 10; i++) {  //Passa pelos 10 lugares da turma
            if (turma[i] != null) { //Existe um aluno nessa posição?
                if (turma[i].getPresenca() == null){ //verifica se o aluno ainda não possui um vetor de presença
                    turma[i].setPresenca(new Boolean[10]); //se não possuir, ele cria um vetor de presença com 10 posições
                }
                turma[i].getPresenca()[dia] = chamada[i]; //registra a presença
            }
        }
        
        System.out.println("Chamada realizada no dia " + dia + ".");
    }

    public void TerminarAula() {
        if (!sala.isOcupada()) {//A sala NÃO está ocupada?
            System.out.println("Não existe aula nela.");
        } else {
            System.out.println("Aula finalizada pelo professor "+ nome + ", matrícula "+ matricula);
            sala.Alternar(); //Então ele inverte o estado da sala, A aula terminou → a sala fica livre.
            sala.setDiaDeAula(sala.getDiaDeAula() + 1); //"Pegue o dia atual da aula, aumente 1 e salve esse novo valor"
        }
    }

}