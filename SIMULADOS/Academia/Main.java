package Academia;

public class Main {

    public static void main(String[] args) {

        Aluno aluno = new Aluno(
            "aluno123",
            "123456",
            "Mensal",
            0,
            0,
            0,
            0);

        // Calculando mensalidade
        aluno.calcularMensalidade();

        // Registrando treino
        try {
            aluno.tempoDeTreino(8, 10);
            aluno.tempoDeTreino(14, 16);
        } catch (HorarioInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Calculando calorias
        aluno.calorias();

        // Exibindo informações
        System.out.println("------------------------");
        System.out.println("Login: " + aluno.getLogin());
        System.out.println("Plano: " + aluno.getPlano());

        System.out.println("Horas totais: " + aluno.getHorasTotaisTreino());
        System.out.println("Horas diárias: " + aluno.getHorasDiariasTreino());
        System.out.println("Calorias: " + aluno.getCaloriasDiarias());
    }
}