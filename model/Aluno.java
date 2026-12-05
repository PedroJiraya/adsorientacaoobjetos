package model;

public class Aluno extends Usuario implements Relatavel {
  private String matricula;
  private Curso curso;

  public Aluno(String nome, String matricula, Curso curso, String login, String senha) {
    super(nome, login, senha);
    setMatricula(matricula);
    setCurso(curso);
  }

  public String getMatricula() {
    return matricula;
  }

  public void setMatricula(String matricula) {
    this.matricula = validarTexto(matricula, "Matrícula inválida!", "SEM-MATRICULA");
  }

  public Curso getCurso() {
    return curso;
  }

  public void setCurso(Curso curso) {
    if (curso != null) {
      this.curso = curso;
    } else {
      System.out.println("Curso inválido!");
    }
  }

  @Override
  public boolean autenticar(String login, String senha) {
    return conferirCredenciais(login, senha);
  }

  @Override
  public String gerarRelatorio() {
    String nomeCurso = (curso != null) ? curso.getNome() : "Sem curso";
    return "[Relatório do Aluno] Nome: " + getNome()
        + " | Matrícula: " + matricula
        + " | Curso: " + nomeCurso
        + " | Login: " + getLogin();
  }

  @Override
  public String toString() {
    String nomeCurso = (curso != null) ? curso.getNome() : "Sem curso";
    return getNome() + " (Matrícula: " + matricula + " | Curso: " + nomeCurso + ")";
  }
}
