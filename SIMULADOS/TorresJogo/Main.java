package TorresJogo;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Criando inimigos
        Inimigo i1 = new Inimigo("Goblin", 100, "Resistente", 20);
        Inimigo i2 = new Inimigo("Orc", 40, "Ferido", 30);
        Inimigo i3 = new Inimigo("Dragao", 80, "Resistente", 50);

        // Criando lista
        ArrayList<Inimigo> inimigos = new ArrayList<>();

        inimigos.add(i1);
        inimigos.add(i2);
        inimigos.add(i3);

        // Criando torre elite
        TorreElite torre = new TorreElite(
            1,
            "Torre Suprema",
            20,
            inimigos,
            true,
            40
        );

        // Criando buffs
        ArrayList<Boolean> buffs = new ArrayList<>();

        buffs.add(true);
        buffs.add(false);
        buffs.add(true);

        // Atacando com buffs
        int eliminados = torre.atacar(buffs);

        System.out.println("Inimigos eliminados: " + eliminados);

        // Exibindo resultado
        for (Inimigo inimigo : inimigos) {

            System.out.println("------------------");
            System.out.println("Nome: " + inimigo.getNome());
            System.out.println("Vida: " + inimigo.getVida());
            System.out.println("Situação: " + inimigo.getSituacao());
        }
    }
}