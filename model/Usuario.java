package model;

public abstract class Usuario implements Autenticacao {
  private String nome;
  private String login;
  private String senha;

  public Usuario(String nome, String login, String senha) {
    setNome(nome);
    setLogin(login);
    setSenha(senha);
  }

  protected String validarTexto(String valor, String mensagemErro, String valorPadrao) {
    if (valor != null && !valor.trim().isEmpty()) {
      return valor.trim();
    }
    System.out.println(mensagemErro);
    return valorPadrao;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = validarTexto(nome, "Nome inválido!", "Não informado");
  }

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = validarTexto(login, "Login inválido!", "sem-login");
  }

  public String getSenha() {
    return senha;
  }

  public void setSenha(String senha) {
    this.senha = validarTexto(senha, "Senha inválida!", "1234");
  }

  protected boolean conferirCredenciais(String loginInformado, String senhaInformada) {
    if (loginInformado == null || senhaInformada == null) {
      return false;
    }
    return this.login.equals(loginInformado.trim()) && this.senha.equals(senhaInformada);
  }
}
