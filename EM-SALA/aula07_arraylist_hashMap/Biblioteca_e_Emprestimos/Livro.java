package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;

public class Livro {
    private String titulo;
    private int codigo;
    private String autor;
    private int QuantidadeDisponivel;
    private double ValorMultaDiaria;
    private boolean disponivel;

    //gets e sets
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getQuantidadeDisponivel() {
        return QuantidadeDisponivel;
    }
    public void setQuantidadeDisponivel(int quantidadeDisponivel) {
        QuantidadeDisponivel = quantidadeDisponivel;
    }
    public double getValorMultaDiaria() {
        return ValorMultaDiaria;
    }
    public void setValorMultaDiaria(double valorMultaDiaria) {
        ValorMultaDiaria = valorMultaDiaria;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    //Construtor
    public Livro(String titulo, int codigo, String autor, int quantidadeDisponivel, 
                                        double valorMultaDiaria, boolean disponivel) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.autor = autor;
        this.QuantidadeDisponivel = quantidadeDisponivel;
        this.ValorMultaDiaria = valorMultaDiaria;
        this.disponivel = disponivel;
    }


}