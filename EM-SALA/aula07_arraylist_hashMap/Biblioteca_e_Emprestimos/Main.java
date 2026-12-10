package aula07_arraylist_hashMap.Biblioteca_e_Emprestimos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Criando a Biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca AA", new ArrayList<>(), new ArrayList<>());

        //Criando Livros
        Livro livro1 = new Livro("Clean Code", 101, "Robert C. Martin", 2, 2.50, true);
        Livro livro2 = new Livro("Java Efetivo", 102, "Joshua Bloch", 1, 3.00, true);
        Livro livro3 = new Livro("Algoritmos", 103, "Thomas Cormen", 5, 4.00, true);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        //Criando Leitores e Bibliotecário
        Leitor leitorComum = new Leitor("Ana Silva", 1001, 20, false);
        LeitorPremium leitorPremium = new LeitorPremium("Carlos Souza", 2001, 25, false, 0, 0);
        Bibliotecario bibliotecario = new Bibliotecario("Mariana Lima", 3001, 32, false, 0, 0, "Atendimento", 99, 3500.0);

        biblioteca.adicionarLeitor(leitorComum);
        biblioteca.adicionarLeitor(leitorPremium);
        biblioteca.adicionarLeitor(bibliotecario);

        //Testando Empréstimo Comum e Zerar Estoque
        System.out.println("--- Teste Leitor Comum ---");
        leitorComum.emprestar(livro2); // Livro 2 tinha qtd 1 -> agora deve ficar 0 e disponivel = false
        System.out.println("Livro 2 disponível após último exemplar? " + livro2.isDisponivel());
        leitorComum.consultarEmprestimos();

        //Testando Devolução
        System.out.println("\n--- Teste Devolução ---");
        leitorComum.devolver(102);
        System.out.println("Livro 2 disponível após devolução? " + livro2.isDisponivel());
        leitorComum.consultarEmprestimos();

        //Testando Pontuação do LeitorPremium (a cada 5 empréstimos -> +10 pontos)
        System.out.println("\n--- Teste Leitor Premium (Pontos) ---");
        for (int i = 1; i <= 5; i++) {
            leitorPremium.emprestar(livro3);
        }
        System.out.println("Total de empréstimos: " + leitorPremium.getTotalEmprestimosFeitos());
        System.out.println("Pontos acumulados: " + leitorPremium.getPontos());

        //Testando Sobrecarga (Empréstimo usando pontos)
        System.out.println("\n--- Teste Sobrecarga (Empréstimo Especial) ---");
        leitorPremium.emprestar(livro1, 10); // Custa 10 pontos
        System.out.println("Pontos restantes após empréstimo especial: " + leitorPremium.getPontos());
        leitorPremium.consultarEmprestimos();

        //Testando Bibliotecário
        System.out.println("\n--- Teste Bibliotecário ---");
        bibliotecario.bloquearLivro(livro1);
        System.out.println("Livro 1 disponível após bloqueio? " + livro1.isDisponivel());
        bibliotecario.liberarLivro(livro1); // Obs: mude para desbloquearLivro se manteve esse nome
        System.out.println("Livro 1 disponível após liberação? " + livro1.isDisponivel());
        bibliotecario.renovarEstoque(livro1, 3);
        System.out.println("Nova quantidade do Livro 1: " + livro1.getQuantidadeDisponivel());

        //Testando Buscas da Biblioteca
        System.out.println("\n--- Teste Buscas na Biblioteca ---");
        Livro livroBuscado = biblioteca.buscarLivro(101);
        if (livroBuscado != null) {
            System.out.println("Livro encontrado: " + livroBuscado.getTitulo());
        }

        Leitor leitorBuscado = biblioteca.buscarLeitor(2001);
        if (leitorBuscado != null) {
            System.out.println("Leitor encontrado: " + leitorBuscado.getNome());
        }
    }
}