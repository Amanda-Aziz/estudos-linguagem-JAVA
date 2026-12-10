package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;

public class LeitorPremium extends Leitor{
    private int pontos;
    private int totalEmprestimosFeitos;

    //gets e sets
    public int getPontos() {
        return pontos;
    }
    public void setPontos(int pontos) {
        this.pontos = pontos;
    }
    public int getTotalEmprestimosFeitos() {
        return totalEmprestimosFeitos;
    }
    public void setTotalEmprestimosFeitos(int totalEmprestimosFeitos) {
        this.totalEmprestimosFeitos = totalEmprestimosFeitos;
    }

    //Construtor
    public LeitorPremium(String nome, int matricula, int idade, boolean bloqueado, int pontos, int totalEmprestimosFeitos){
        super(nome, matricula, idade, bloqueado);
        this.pontos = pontos;
        this.totalEmprestimosFeitos = totalEmprestimosFeitos;
    }

    //Métodos
// A classe deve herdar da classe Leitor e possuir os seguintes atributos
// adicionais:
// - Pontos — int;
// - Total de empréstimos realizados — int.
// O método Emprestar deverá ser sobrescrito.
// Além do comportamento existente na classe Leitor, sempre que um
// empréstimo for realizado com sucesso:
// - Some 1 ao total de empréstimos;
// - A cada 5 empréstimos realizados, o leitor deverá receber 10 pontos

    @Override
    public void emprestar(Livro livro) {
        if(!isBloqueado() && livro.isDisponivel()){
            super.emprestar(livro);
            totalEmprestimosFeitos++;   
            if(totalEmprestimosFeitos % 5 == 0){ //verifica se completou um ciclo de 5 empréstimos (5, 10, 15...)
                pontos += 10;
            }
        }
    }

    //sobrecarga do metodo emprestar
    public void emprestar(Livro livro, int pontosNecessarios){  
        if(!isBloqueado() && livro.isDisponivel() && pontos >= pontosNecessarios){
            super.emprestar(livro);
            pontos -= pontosNecessarios; //deduz os pontos necessários para o empréstimo
        }
    }

    
}