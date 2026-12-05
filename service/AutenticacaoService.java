package service;

import java.util.ArrayList;
import java.util.List;
import model.Usuario;
import repository.AdministradorRepository;
import repository.AlunoRepository;
import repository.ProfessorRepository;

public class AutenticacaoService {
  private AlunoRepository alunoRepository;
  private ProfessorRepository professorRepository;
  private AdministradorRepository administradorRepository;

  public AutenticacaoService(
      AlunoRepository alunoRepository,
      ProfessorRepository professorRepository,
      AdministradorRepository administradorRepository) {
    this.alunoRepository = alunoRepository;
    this.professorRepository = professorRepository;
    this.administradorRepository = administradorRepository;
  }

  public Usuario autenticar(String login, String senha) {
    List<Usuario> usuarios = new ArrayList<>();
    usuarios.addAll(alunoRepository.listarTodos());
    usuarios.addAll(professorRepository.listarTodos());
    usuarios.addAll(administradorRepository.listarTodos());

    for (Usuario usuario : usuarios) {
      if (usuario.autenticar(login, senha)) {
        return usuario;
      }
    }
    return null;
  }
}
