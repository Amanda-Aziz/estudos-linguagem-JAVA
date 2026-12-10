package aula09_excecoes.atividade_09_1;
import java.util.Scanner;

public class ExercicioSoma {
    public static void somarNumeros(Scanner scanner) throws AcimaDeCemException {
        double soma = 0;
        int quantidade = 0;

        while (true) {
            System.out.print("Digite um numero: ");
            try {
                double numero = Double.parseDouble(scanner.nextLine());
                if (soma + numero > 100) {
                    throw new AcimaDeCemException(soma, quantidade);
                }
                soma += numero;
                quantidade++;
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida! Digite um numero valido.");
            }
        }
        
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            somarNumeros(scanner);
        } catch (AcimaDeCemException e) {
            System.out.println(e.getMessage());
            System.out.println("Valor somado (antes de ultrapassar 100): " + e.getSomaAnterior());
            System.out.println("Quantidade de numeros somados: " + e.getQuantidade());
            double media = e.getQuantidade() > 0 ? e.getSomaAnterior() / e.getQuantidade() : 0;
            System.out.println("Media: " + media);
        } finally {
            scanner.close();
        }
    }
}
