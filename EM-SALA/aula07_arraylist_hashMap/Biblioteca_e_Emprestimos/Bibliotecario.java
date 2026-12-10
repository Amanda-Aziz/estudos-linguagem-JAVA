package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;

public class Bibliotecario extends LeitorPremium {
    private String setor;
    private int codigoFuncional;
    private double salario;

    //gets e sets
    public String getSetor() {
        return setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }
    public int getCodigoFuncional() {
        return codigoFuncional;
    }
    public void setCodigoFuncional(int codigoFuncional) {
        this.codigoFuncional = codigoFuncional;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    //Construtor
    public Bibliotecario(String nome, int matricula, int idade, boolean bloqueado, int pontos, 
                int totalEmprestimosFeitos, String setor, int codigoFuncional, double salario) {
        super(nome, matricula, idade, bloqueado, pontos, totalEmprestimosFeitos);
        this.setor = setor;
        this.codigoFuncional = codigoFuncional;
        this.salario = salario;
    }
    
    //-------------------------------- METODOS

    public void renovarEstoque(Livro livro, int quantidade){
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + quantidade);
        livro.setDisponivel(true);
    }

    public void bloquearLivro(Livro livro){
        livro.setDisponivel(false);
    }
    public void liberarLivro(Livro livro){
        if(livro.getQuantidadeDisponivel() > 0){
            livro.setDisponivel(true);
        }
    }

}
