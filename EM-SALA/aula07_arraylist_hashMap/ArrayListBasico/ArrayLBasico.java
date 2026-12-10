package aula07_arraylist_hashMap.ArrayListBasico;
import java.util.ArrayList;

public class ArrayLBasico {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Amanda");
        nomes.add("Pedro");
        nomes.add("Jose");
        nomes.add("Alessandra");
        nomes.add("Eduarda");

        System.out.println("Lista de nomes:");

        for (String nome : nomes) { //for each
            System.out.println(nome);
        }

        //Como ficaria usando for tradicional
        // for (int i = 0; i < nomes.size(); i++) {
        //     System.out.println(nomes.get(i));
        // }

    }
}
