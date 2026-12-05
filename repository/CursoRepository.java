package repository;

import model.Curso;

public class CursoRepository extends BaseRepository<Curso> {

  public Curso buscarPorCodigo(String codigo) {
    if (codigo == null) {
      return null;
    }
    for (Curso curso : itens) {
      if (curso.getCodigo().equalsIgnoreCase(codigo.trim())) {
        return curso;
      }
    }
    return null;
  }
}
