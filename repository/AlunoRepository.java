package repository;

import model.Aluno;

public class AlunoRepository extends BaseRepository<Aluno> {

  public Aluno buscarPorMatricula(String matricula) {
    if (matricula == null) {
      return null;
    }
    for (Aluno aluno : itens) {
      if (aluno.getMatricula().equalsIgnoreCase(matricula.trim())) {
        return aluno;
      }
    }
    return null;
  }
}
