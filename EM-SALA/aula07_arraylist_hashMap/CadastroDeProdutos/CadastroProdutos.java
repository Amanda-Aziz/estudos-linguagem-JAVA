package aula07_arraylist_hashMap.CadastroDeProdutos;
import java.util.HashMap;
import java.util.Scanner;

public class CadastroProdutos {
    public static void main(String[] args) {
        HashMap<String, Double> produtos = new HashMap<>();
        produtos.put("Carne", 5.50);
        produtos.put("Racao", 7.80);
        produtos.put("Macarrao", 4.20);
        produtos.put("Cafe", 14.90);
        produtos.put("Leite", 4.75);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nome do produto para consultar o preço: ");
        String busca = scanner.nextLine();

        if (produtos.containsKey(busca)) {
            System.out.printf("Preço de %s: R$ %.2f%n", busca, produtos.get(busca));
        } else {
            System.out.println("Produto não encontrado.");
        }

        scanner.close();
    }
}
