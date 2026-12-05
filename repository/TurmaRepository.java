package repository;

import model.Turma;

public class TurmaRepository extends BaseRepository<Turma> {

  public Turma buscarPorCodigo(String codigo) {
    if (codigo == null) {
      return null;
    }
    for (Turma turma : itens) {
      if (turma.getCodigo().equalsIgnoreCase(codigo.trim())) {
        return turma;
      }
    }
    return null;
  }
}
