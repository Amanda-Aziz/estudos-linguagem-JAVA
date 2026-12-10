package Academia;

public class Aluno extends Usuario implements Treinamento {
    private double horasTotaisTreino;
    private double horasDiariasTreino;
    private double caloriasDiarias;

    // Getters e Setters
    public double getHorasTotaisTreino() {
        return horasTotaisTreino;
    }

    public void setHorasTotaisTreino(double horasTotaisTreino) {
        this.horasTotaisTreino = horasTotaisTreino;
    }

    public double getHorasDiariasTreino() {
        return horasDiariasTreino;
    }

    public void setHorasDiariasTreino(double horasDiariasTreino) {
        this.horasDiariasTreino = horasDiariasTreino;
    }

    public double getCaloriasDiarias() {
        return caloriasDiarias;
    }

    public void setCaloriasDiarias(double caloriasDiarias) {
        this.caloriasDiarias = caloriasDiarias;
    }

    public Aluno(String login, String senha, String plano, double mensalidade, 
            double horasTotaisTreino, double horasDiariasTreino, double caloriasDiarias) {

        super(login, senha, plano, mensalidade);
        this.horasTotaisTreino = horasTotaisTreino;
        this.horasDiariasTreino = horasDiariasTreino;
        this.caloriasDiarias = caloriasDiarias;
    }

    // Questão 4 - Calcular mensalidade

    @Override
    public void calcularMensalidade() {

        if (getPlano().equalsIgnoreCase("Mensal")) {

            setMensalidade(100);

        } else if (getPlano().equalsIgnoreCase("Anual")) {

            setMensalidade(80);

        } else if (getPlano().equalsIgnoreCase("Especial")) {

            setMensalidade(55);

        } else {

            System.out.println("Plano inválido!");
            return;
        }

        System.out.println("Mensalidade: R$ " + getMensalidade());
    }

    // Questão 4 - Calcular tempo de treino

    @Override
    public void tempoDeTreino(int horaInicio, int horaFim)
            throws HorarioInvalidoException {

        if (horaInicio < 5 || horaInicio >= 22) {
            throw new HorarioInvalidoException(
                "Horário de início inválido! A academia funciona das 05h às 22h."
            );
        }

        if (horaFim <= 5 || horaFim > 22) {
            throw new HorarioInvalidoException(
                "Horário de término inválido! A academia funciona das 05h às 22h."
            );
        }

        if (horaFim <= horaInicio) {
            throw new HorarioInvalidoException(
                "O horário final deve ser maior que o horário inicial."
            );
        }

        double duracao = horaFim - horaInicio;

        horasTotaisTreino += duracao;
        horasDiariasTreino += duracao;

        System.out.println("Treino registrado com sucesso!");
        System.out.println("Duração: " + duracao + " horas.");
    }

    // Questão 4 - Calcular calorias

    @Override
    public void calorias() {
        caloriasDiarias = horasTotaisTreino * 500;
        System.out.println("Calorias calculadas: " + caloriasDiarias + " KCal");
    }

}