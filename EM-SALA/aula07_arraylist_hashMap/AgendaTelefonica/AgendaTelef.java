package aula07_arraylist_hashMap.AgendaTelefonica;
import java.util.HashMap;
import java.util.Scanner;

public class AgendaTelef{
    public static void main(String[] args) {
        HashMap<String, String> agenda = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- AGENDA TELEFÔNICA ---");
            System.out.println("1. Cadastrar contato");
            System.out.println("2. Consultar contato");
            System.out.println("3. Remover contato");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    agenda.put(nome, telefone);
                    System.out.println("Contato salvo!");
                    break;
                case 2:
                    System.out.print("Nome para consulta: ");
                    String nomeBusca = scanner.nextLine();
                    if (agenda.containsKey(nomeBusca)) {
                        System.out.println("Telefone: " + agenda.get(nomeBusca));
                    } else {
                        System.out.println("Contato não encontrado.");
                    }
                    break;
                case 3:
                    System.out.print("Nome para remover: ");
                    String nomeRemove = scanner.nextLine();
                    if (agenda.remove(nomeRemove) != null) {
                        System.out.println("Contato removido!");
                    } else {
                        System.out.println("Contato não encontrado.");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
