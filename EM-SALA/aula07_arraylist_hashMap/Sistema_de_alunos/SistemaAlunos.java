package aula07_arraylist_hashMap.Sistema_de_alunos;
import java.util.HashMap;
import java.util.Scanner;

public class SistemaAlunos {
    public static void main(String[] args) {
        HashMap<Integer, Aluno> alunos = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- SISTEMA DE ALUNOS ---");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Procurar por matrícula");
            System.out.println("3. Listar todos os alunos");
            System.out.println("4. Alterar nota");
            System.out.println("5. Remover cadastro");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Matrícula: ");
                    int mat = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Nota: ");
                    double nota = scanner.nextDouble();
                    alunos.put(mat, new Aluno(mat, nome, nota));
                    System.out.println("Aluno cadastrado!");
                    break;

                case 2:
                    System.out.print("Matrícula para busca: ");
                    int matBusca = scanner.nextInt();
                    Aluno encontrado = alunos.get(matBusca);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 3:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado.");
                    } else {
                        for (Aluno a : alunos.values()) {
                            System.out.println(a);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Matrícula do aluno: ");
                    int matNota = scanner.nextInt();
                    Aluno alunoNota = alunos.get(matNota);
                    if (alunoNota != null) {
                        System.out.print("Nova nota: ");
                        double novaNota = scanner.nextDouble();
                        alunoNota.setNota(novaNota);
                        System.out.println("Nota atualizada!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Matrícula para remover: ");
                    int matRemove = scanner.nextInt();
                    if (alunos.remove(matRemove) != null) {
                        System.out.println("Cadastro removido!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}