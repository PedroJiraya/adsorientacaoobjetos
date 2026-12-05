package repository;

import model.Professor;

public class ProfessorRepository extends BaseRepository<Professor> {

  public Professor buscarPorRegistro(String registro) {
    if (registro == null) {
      return null;
    }
    for (Professor professor : itens) {
      if (professor.getRegistro().equalsIgnoreCase(registro.trim())) {
        return professor;
      }
    }
    return null;
  }
}
