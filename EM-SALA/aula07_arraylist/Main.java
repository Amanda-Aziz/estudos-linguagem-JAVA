package aula07_arraylist;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();

        System.out.println(nomes);

        nomes.add("Pedro");
        nomes.add("Amanda");
        nomes.add("Thais");

        System.out.println(nomes);
    }
}
