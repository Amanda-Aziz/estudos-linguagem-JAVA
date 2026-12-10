package aula04_obj_classes_tipos.atividade4_1;

public class Cliente {
    private Ticket entrada;
    private String nome;
    private double valor;

    // GETS E SETS
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public Ticket getEntrada() {
        return entrada;
    }
    public void setEntrada(Ticket entrada) {
        this.entrada = entrada;
    }

    // Construtor sem ticket
    public Cliente(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    // Construtor com ticket
    public Cliente(Ticket entrada, String nome, double valor) {
        this.entrada = entrada;
        this.nome = nome;
        this.valor = valor;
    }

    // MÉTODO
    public void calculo() {

        if (entrada != null) {
            System.out.println("Desconto anunciado: " + entrada.getDesconto());
            double novovalor = valor - (entrada.getDesconto() * valor);

            System.out.println("Novo valor: " + novovalor);
            System.out.println("O valor do Ticket é: " + valor);
            System.out.println("E o tipo do Ticket é: " + entrada);

        } else {
            System.out.println("\nTicket não inserido.");
        }
    }
    
}
