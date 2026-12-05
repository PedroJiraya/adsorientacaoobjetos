package model;

public class CursoPresencial extends Curso {
  private String salaDeAula;

  public CursoPresencial(String nome, String codigo, double cargaHoraria, String salaDeAula) {
    super(nome, codigo, cargaHoraria);
    setSalaDeAula(salaDeAula);
  }

  public String getSalaDeAula() {
    return salaDeAula;
  }

  public void setSalaDeAula(String salaDeAula) {
    if (salaDeAula != null && !salaDeAula.trim().isEmpty()) {
      this.salaDeAula = salaDeAula.trim();
    } else {
      System.out.println("Sala de aula inválida!");
      this.salaDeAula = "A definir";
    }
  }

  @Override
  public String detalharCurso() {
    return super.detalharCurso() + " | Modalidade: Presencial | Sala de Aula: " + salaDeAula;
  }
}
