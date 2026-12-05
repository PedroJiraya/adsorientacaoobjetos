package model;

public class Avaliacao {
  private double nota;
  private String descricao;
  private Aluno aluno;

  public Avaliacao(Aluno aluno, String descricao, double nota) {
    this.aluno = aluno;
    if (descricao != null && !descricao.trim().isEmpty()) {
      this.descricao = descricao.trim();
    } else {
      System.out.println("Descrição da avaliação inválida!");
      this.descricao = "Sem descrição";
    }
    this.atribuirNota(nota);
  }

  public double getNota() {
    return nota;
  }

  public String getDescricao() {
    return descricao;
  }

  public Aluno getAluno() {
    return aluno;
  }

  public boolean atribuirNota(double valor) {
    if (valor >= 0 && valor <= 10) {
      this.nota = valor;
      return true;
    } else {
      System.out.println("Nota inválida! Deve ser entre 0 e 10.");
      return false;
    }
  }

  @Override
  public String toString() {
    String nomeAluno = (aluno != null) ? aluno.getNome() : "Aluno não informado";
    return descricao + " | Aluno: " + nomeAluno + " | Nota: " + nota;
  }
}
