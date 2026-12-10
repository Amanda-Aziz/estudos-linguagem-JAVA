package aula04_obj_classes_tipos.atividade4_1;
public enum Ticket { 
    NORMAL(0.0),
    MEIA_ENTRADA(0.5),
    VIP(0.1);

    private final double desconto;

    // Construtor
    Ticket(double desconto) {
        this.desconto = desconto;
    }

    // Getter
    public double getDesconto() {
        return desconto;
    }
}