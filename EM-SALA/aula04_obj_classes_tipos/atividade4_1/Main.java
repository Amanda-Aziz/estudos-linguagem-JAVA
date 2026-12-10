package aula04_obj_classes_tipos.atividade4_1;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Pedro", 30.0);

        c1.calculo(); // Ticket não inserido
        c1.setEntrada(Ticket.NORMAL);
        c1.calculo(); // Cálculo normal

        System.out.println("TESTE: " + (30 * Ticket.NORMAL.getDesconto()));

        System.out.println(c1.getNome());
        System.out.println(c1);
        System.out.println("\n");
    }
}
