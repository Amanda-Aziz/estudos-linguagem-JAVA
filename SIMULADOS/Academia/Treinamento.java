package Academia;

public interface Treinamento {
    void tempoDeTreino(int horaInicio, int horaFim) throws HorarioInvalidoException;
    void calorias();
}