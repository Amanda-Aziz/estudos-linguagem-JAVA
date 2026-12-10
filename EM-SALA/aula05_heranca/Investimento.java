package aula05_heranca;
import java.util.Random;

public class Investimento extends Conta {
    private String risco;
    
    //get e set
    public String getRisco() {
        return risco;
    }
    public void setRisco(String risco) {
        this.risco = risco;
    }

    //construtor
    public Investimento(String agencia, String numero, double saldo, String risco) {
        super(agencia, numero, saldo); //super chama o construtor da classe mãe (Conta)
        this.risco = risco;
    }

    public void investir(double valor){ //random é uma classe que gera números aleatórios
        Random gerador = new Random(); //cria um objeto da classe Random

        int sorteio = gerador.nextInt(100);

        if (risco.equals("baixo")){ //equals compara se o valor da variável risco é igual a "baixo"
            if (sorteio < 85) {
                double rendimento = valor * 0.025; //25% de rendimento
                setSaldo(getSaldo() + rendimento);
            }
        }
        else if (risco.equals("medio")) {
            if (sorteio < 45) {
                double rendimento = valor * 0.30; //30% de rendimento
                setSaldo(getSaldo() + rendimento);
            }
        } 
        else if (risco.equals("alto")) {
            if (sorteio < 2) {
                double rendimento = valor * 1.00; //100% de rendimento
                setSaldo(getSaldo() + rendimento);
            }
        }

    }
    
}