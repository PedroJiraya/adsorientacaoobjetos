package model;

public class Administrador extends Usuario {
  private String cargo;

  public Administrador(String nome, String login, String senha, String cargo) {
    super(nome, login, senha);
    setCargo(cargo);
  }

  public String getCargo() {
    return cargo;
  }

  public void setCargo(String cargo) {
    this.cargo = validarTexto(cargo, "Cargo inválido!", "Administrador");
  }

  @Override
  public boolean autenticar(String login, String senha) {
    return conferirCredenciais(login, senha);
  }

  @Override
  public String toString() {
    return getNome() + " - " + cargo + " (Login: " + getLogin() + ")";
  }
}
