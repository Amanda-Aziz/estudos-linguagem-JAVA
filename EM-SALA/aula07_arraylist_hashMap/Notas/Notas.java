package aula07_arraylist_hashMap.Notas;
import java.util.ArrayList;

public class Notas {
    public static void main(String[] args) {
        ArrayList<Double> notas = new ArrayList<>();
        notas.add(9.5);
        notas.add(10.0);
        notas.add(4.5);
        notas.add(8.6);
        notas.add(6.0);

        double soma = 0;
        int acimaDaMedia = 0;

        for (int i = 0; i < notas.size(); i++) {
            soma += notas.get(i);
        }

        double media = soma / notas.size();

        for (int i = 0; i < notas.size(); i++) {
            if (notas.get(i) > media) {
                acimaDaMedia++;
            }
        }

        System.out.printf("Média das notas: %.2f%n", media);
        System.out.println("Quantidade de notas acima da média: " + acimaDaMedia);
    }
}