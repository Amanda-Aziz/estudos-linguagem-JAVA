package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;
import java.util.ArrayList;

public class Leitor {
    private String nome;
    private int matricula;
    private int idade;
    private boolean bloqueado;
    private ArrayList<Livro> livrosEmprestados;

    //gets e sets
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public boolean isBloqueado() {
        return bloqueado;
    }
    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }
    public ArrayList<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }
    public void setLivrosEmprestados(ArrayList<Livro> livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;
    }
    
    //Contrutor
    public Leitor(String nome, int matricula, int idade, boolean bloqueado) {
        this.nome = nome;
        this.matricula = matricula;
        this.idade = idade;
        this.bloqueado = bloqueado;
        this.livrosEmprestados = new ArrayList<>();
    }

    //Métodos

    public void emprestar(Livro livro) {
        if (!bloqueado && livro.isDisponivel()) {
            livrosEmprestados.add(livro);
            livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);
        
            // Verifica logo após diminuir o estoque
            if (livro.getQuantidadeDisponivel() == 0) {
                livro.setDisponivel(false);
            }
        }
    }


    public void devolver(int codigo) {
        for (Livro livro : livrosEmprestados) {
            if (livro.getCodigo() == codigo) {
                livrosEmprestados.remove(livro);
                livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);
                livro.setDisponivel(true);
                return; // é necessario por conta do for each
            }
        }
    }



    public void consultarEmprestimos(){
        if(livrosEmprestados.isEmpty()){ //empty verifica se a lista está vazia
            System.out.println("Não há livros emprestados.");
        } 
        else {
            System.out.println("Livros emprestados:");
            for(Livro livro : livrosEmprestados){
                System.out.println(livro.getTitulo());
            }
        }
    }

}