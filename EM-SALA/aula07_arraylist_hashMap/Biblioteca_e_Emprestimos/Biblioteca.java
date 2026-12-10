package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;
import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<Livro> livros;
    private ArrayList<Leitor> leitores;

    //gets e sets
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Livro> getLivros() {
        return livros;
    }
    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }
    public ArrayList<Leitor> getLeitores() {
        return leitores;
    }
    public void setLeitores(ArrayList<Leitor> leitores) {
        this.leitores = leitores;
    }
    
    //Construtor
    public Biblioteca(String nome, ArrayList<Livro> livros, ArrayList<Leitor> leitores) {
        this.nome = nome;
        this.livros = livros;
        this.leitores = leitores;
    }
    
    //-------------------------------- METODOS

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }
    public void adicionarLeitor(Leitor leitor){
        leitores.add(leitor);
    }

    public Livro buscarLivro(int codigo) {
        for (Livro livro : livros) {
            if (livro.getCodigo() == codigo) {
                return livro;
            }
        }
        return null;
    }

    public Leitor buscarLeitor(int matricula) {
        for (Leitor leitor : leitores) {
            if (leitor.getMatricula() == matricula) {
                return leitor;
            }
        }
        return null;
    }


    public void livrosDisponiveis(){
        System.out.println("----- Livros disponíveis da biblioteca -----");
        for(Livro livro : livros){
            if(livro.isDisponivel()){
                System.out.println(livro);
            }
        }
    }

}
