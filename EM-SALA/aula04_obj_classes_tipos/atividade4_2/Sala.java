    package aula04_obj_classes_tipos.atividade4_2;
    public class Sala{
        private String nome;
        private boolean ocupada;
        private Aluno[] turma; //o objeto Sala tem um atributo chamado turma, que é um vetor de objetos Aluno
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

        //CONSTRUTOR: este é usado para criar uma sala com apenas o nome e a ocupação definidos, e inicializa o vetor de objetos Aluno com tamanho 10 e o dia de aula com 0
        public Sala(String nome, boolean ocupada) {
            this.nome = nome;
            this.ocupada = ocupada;
            this.turma = new Aluno[10]; //o vetor de objetos Aluno é inicializado com tamanho 10, ou seja, a sala pode ter no máximo 10 alunos
            this.diaDeAula = 0; //inicialmente, o dia de aula é 0, pois ainda não houve nenhuma aula
        }
        //este é usado para criar uma sala com todos os atributos definidos, incluindo o vetor de objetos Aluno e o dia de aula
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