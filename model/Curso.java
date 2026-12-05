package model;

public class Curso implements Relatavel {
  private String nome;
  private String codigo;
  private double cargaHoraria;

  public Curso(String nome, String codigo, double cargaHoraria) {
    setNome(nome);
    setCodigo(codigo);
    setCargaHoraria(cargaHoraria);
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    if (nome != null && !nome.trim().isEmpty()) {
      this.nome = nome.trim();
    } else {
      System.out.println("Nome do curso inválido!");
      this.nome = "Não informado";
    }
  }

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    if (codigo != null && !codigo.trim().isEmpty()) {
      this.codigo = codigo.trim();
    } else {
      System.out.println("Código do curso inválido!");
      this.codigo = "SEM-CODIGO";
    }
  }

  public double getCargaHoraria() {
    return cargaHoraria;
  }

  public void setCargaHoraria(double cargaHoraria) {
    if (cargaHoraria > 0) {
      this.cargaHoraria = cargaHoraria;
    } else {
      System.out.println("Carga horária inválida! Deve ser maior que zero.");
      this.cargaHoraria = 1;
    }
  }

  public String detalharCurso() {
    return nome + " (" + codigo + ") - " + cargaHoraria + "h";
  }

  @Override
  public String gerarRelatorio() {
    return "[Relatório do Curso] " + detalharCurso();
  }

  @Override
  public String toString() {
    return detalharCurso();
  }
}
