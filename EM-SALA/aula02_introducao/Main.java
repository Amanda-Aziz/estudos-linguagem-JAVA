package aula02_introducao;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Testando entrada de dados
        System.out.println("Digite seu nome:");
        String nome = entrada.nextLine(); 

        System.out.println("Digite sua idade:");
        int idade = entrada.nextInt();

        System.out.println("\nNome: " + nome);
        System.out.println("Idade: " + idade);

        // Testando condição
        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        // Testando método soma
        System.out.println("\nDigite dois numeros para somar:");

        int numero1 = entrada.nextInt();
        int numero2 = entrada.nextInt();

        int resultado = Introducao.soma(numero1, numero2);

        System.out.println("Resultado: " + resultado);

        // Testando vetores
        int[] vetor = {10, 20, 30};

        System.out.println("\nElementos do vetor:");

        for (int numero : vetor) {
            System.out.println(numero);
        }

        // Testando fechamento do Scanner
        entrada.close();
    }
}