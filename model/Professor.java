package model;

public class Professor extends Usuario implements Relatavel {
  private String especialidade;
  private String registro;

  public Professor(String nome, String especialidade, String registro, String login, String senha) {
    super(nome, login, senha);
    setEspecialidade(especialidade);
    setRegistro(registro);
  }

  public String getEspecialidade() {
    return especialidade;
  }

  public void setEspecialidade(String especialidade) {
    this.especialidade = validarTexto(especialidade, "Especialidade inválida!", "Não informada");
  }

  public String getRegistro() {
    return registro;
  }

  public void setRegistro(String registro) {
    this.registro = validarTexto(registro, "Registro do professor inválido!", "SEM-REGISTRO");
  }

  @Override
  public boolean autenticar(String login, String senha) {
    return conferirCredenciais(login, senha);
  }

  @Override
  public String gerarRelatorio() {
    return "[Relatório do Professor] Nome: " + getNome()
        + " | Especialidade: " + especialidade
        + " | Registro: " + registro
        + " | Login: " + getLogin();
  }

  @Override
  public String toString() {
    return getNome() + " - " + especialidade + " (Registro: " + registro + ")";
  }
}
