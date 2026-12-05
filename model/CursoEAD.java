package model;

public class CursoEAD extends Curso {
  private String plataforma;

  public CursoEAD(String nome, String codigo, double cargaHoraria, String plataforma) {
    super(nome, codigo, cargaHoraria);
    setPlataforma(plataforma);
  }

  public String getPlataforma() {
    return plataforma;
  }

  public void setPlataforma(String plataforma) {
    if (plataforma != null && !plataforma.trim().isEmpty()) {
      this.plataforma = plataforma.trim();
    } else {
      System.out.println("Plataforma virtual inválida!");
      this.plataforma = "A definir";
    }
  }

  @Override
  public String detalharCurso() {
    return super.detalharCurso() + " | Modalidade: EAD | Plataforma: " + plataforma;
  }
}
