package aula09_excecoes.atividade_09_1;
import java.util.Scanner;

public class ExercicioVetor {
    public static void main(String[] args) {
        int[] vetor = new int[10];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Preencha o vetor de 10 posicoes (digite 'sair' para encerrar):");
        
        while (true) {
            try {
                System.out.print("Informe a posicao (0 a 9) ou 'sair': ");
                String posStr = scanner.nextLine();
                if (posStr.equalsIgnoreCase("sair")) {
                    break;
                }
                int posicao = Integer.parseInt(posStr);

                System.out.print("Informe o valor inteiro: ");
                int valor = Integer.parseInt(scanner.nextLine());

                vetor[posicao] = valor;
                System.out.println("Valor " + valor + " inserido na posicao " + posicao + ".");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro: Posicao inexistente no vetor! Informe um indice entre 0 e 9.");
            } catch (NumberFormatException e) {
                System.out.println("Erro: Valor informado nao e um numero inteiro valido!");
            }
        }

        System.out.print("Vetor final: [");

        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + (i < vetor.length - 1 ? ", " : ""));
        }

        System.out.println("]");
        scanner.close();
    }
}