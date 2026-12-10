package Academia;

public abstract class Usuario {
    private String login;
    private String senha;
    private String plano;
    private double mensalidade;

    // Getters e Setters

    public String getLogin() {
        return login;
    }
    public void setLogin(String login) {
        this.login = login;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    public String getPlano() {
        return plano;
    }
    public void setPlano(String plano) {
        this.plano = plano;
    }
    public double getMensalidade() {
        return mensalidade;
    }
    public void setMensalidade(double mensalidade) {
        this.mensalidade = mensalidade;
    }

    public Usuario(String login, String senha, String plano, double mensalidade) {
        this.login = login;
        this.senha = senha;
        this.plano = plano;
        this.mensalidade = mensalidade;
    }

    public abstract void calcularMensalidade();
}