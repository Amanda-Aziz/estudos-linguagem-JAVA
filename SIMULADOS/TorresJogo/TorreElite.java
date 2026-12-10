package TorresJogo;
import java.util.ArrayList;

public class TorreElite extends Torre {
    private double danoCritico;

    public TorreElite(int codigo, String nome, double danoBase,
                      ArrayList<Inimigo> inimigosAlcancados,
                      boolean ativa, double danoCritico) {

        super(codigo, nome, danoBase, inimigosAlcancados, ativa);

        this.danoCritico = danoCritico;
    }

    // Questão 3 - Sobrescrita do método atacar()
    @Override
    public int atacar() {

        ArrayList<Inimigo> inimigos = getInimigosAlcancados();

        for (Inimigo inimigo : inimigos) {

            if (inimigo.getSituacao().equals("Eliminado")) {
                continue;
            }

            double dano;

            if (inimigo.getSituacao().equals("Resistente")) {
                dano = getDanoBase();

            } else {
                dano = danoCritico;
            }

            inimigo.setVida(inimigo.getVida() - dano);

            atualizarSituacao(inimigo);
        }

        return contarEliminados(inimigos);
    }

    // Questão 4 - Sobrecarga do método atacar()
    public int atacar(ArrayList<Boolean> buffs) {

        ArrayList<Inimigo> inimigos = getInimigosAlcancados();

        for (int i = 0; i < inimigos.size(); i++) {

            Inimigo inimigo = inimigos.get(i);

            if (inimigo.getSituacao().equals("Eliminado")) {
                continue;
            }

            double dano;

            if (inimigo.getSituacao().equals("Resistente")) {
                dano = getDanoBase();

            } else {
                dano = danoCritico;
            }

            // Verifica se o inimigo recebeu buff
            if (buffs.get(i)) {
                dano += 10;
            }

            inimigo.setVida(inimigo.getVida() - dano);

            atualizarSituacao(inimigo);
        }

        return contarEliminados(inimigos);
    }

    // Atualiza a situação do inimigo
    private void atualizarSituacao(Inimigo inimigo) {

        if (inimigo.getVida() > 50) {
            inimigo.setSituacao("Resistente");

        } else if (inimigo.getVida() > 0) {
            inimigo.setSituacao("Ferido");

        } else {
            inimigo.setSituacao("Eliminado");
        }
    }

    // Conta quantos inimigos estão eliminados
    private int contarEliminados(ArrayList<Inimigo> inimigos) {

        int quantidade = 0;

        for (Inimigo inimigo : inimigos) {

            if (inimigo.getSituacao().equals("Eliminado")) {
                quantidade++;
            }
        }

        return quantidade;
    }

    // Getter e Setter
    public double getDanoCritico() {
        return danoCritico;
    }

    public void setDanoCritico(double danoCritico) {
        this.danoCritico = danoCritico;
    }
}