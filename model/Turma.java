package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
  private String codigo;
  private Professor professor;
  private Curso curso;
  private List<Aluno> listaAlunos;
  private List<Avaliacao> avaliacoes;

  public Turma(String codigo, Professor professor, Curso curso) {
    if (codigo != null && !codigo.trim().isEmpty()) {
      this.codigo = codigo.trim();
    } else {
      System.out.println("Código da turma inválido!");
      this.codigo = "SEM-CODIGO";
    }
    this.professor = professor;
    this.curso = curso;
    this.listaAlunos = new ArrayList<>();
    this.avaliacoes = new ArrayList<>();
  }

  public String getCodigo() {
    return codigo;
  }

  public Professor getProfessor() {
    return professor;
  }

  public void setProfessor(Professor professor) {
    this.professor = professor;
  }

  public Curso getCurso() {
    return curso;
  }

  public int getQuantidadeAlunos() {
    return listaAlunos.size();
  }

  public List<Aluno> getListaAlunos() {
    return new ArrayList<>(listaAlunos);
  }

  public List<Avaliacao> getAvaliacoes() {
    return new ArrayList<>(avaliacoes);
  }

  public boolean adicionarAluno(Aluno aluno) {
    if (aluno == null) {
      System.out.println("Aluno inválido!");
      return false;
    }
    if (this.listaAlunos.contains(aluno)) {
      System.out.println("Aluno " + aluno.getNome() + " já está matriculado nesta turma.");
      return false;
    }
    this.listaAlunos.add(aluno);
    return true;
  }

  public boolean removerAluno(Aluno aluno) {
    if (aluno != null) {
      return this.listaAlunos.remove(aluno);
    }
    return false;
  }

  public boolean adicionarAvaliacao(Avaliacao avaliacao) {
    if (avaliacao == null || avaliacao.getAluno() == null) {
      System.out.println("Avaliação inválida!");
      return false;
    }
    if (!this.listaAlunos.contains(avaliacao.getAluno())) {
      System.out.println("Não foi possível registrar: o aluno " + avaliacao.getAluno().getNome()
          + " não está matriculado na turma " + this.codigo + ".");
      return false;
    }
    this.avaliacoes.add(avaliacao);
    return true;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    String nomeProfessor = (professor != null) ? professor.getNome() : "Não definido";
    String detalheCurso = (curso != null) ? curso.detalharCurso() : "Não definido";

    sb.append("| Turma: ").append(codigo)
        .append("\n| Professor: ").append(nomeProfessor)
        .append("\n| Curso: ").append(detalheCurso)
        .append("\n| Quantidade de alunos: ").append(listaAlunos.size())
        .append("\n| Alunos:\n");

    if (this.listaAlunos.isEmpty()) {
      sb.append("  (Nenhum aluno matriculado)\n");
    } else {
      for (Aluno aluno : this.listaAlunos) {
        sb.append("  - ").append(aluno.getNome())
            .append(" (").append(aluno.getMatricula()).append(")\n");
      }
    }

    sb.append("| Avaliações:\n");
    if (this.avaliacoes.isEmpty()) {
      sb.append("  (Nenhuma avaliação registrada)\n");
    } else {
      for (Avaliacao avaliacao : this.avaliacoes) {
        sb.append("  - ").append(avaliacao).append("\n");
      }
    }

    return sb.toString();
  }
}
