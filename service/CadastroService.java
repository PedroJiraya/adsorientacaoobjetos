package service;

import java.util.List;
import model.Administrador;
import model.Aluno;
import model.Curso;
import model.CursoEAD;
import model.CursoPresencial;
import model.Professor;
import repository.AdministradorRepository;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;

public class CadastroService {
  private CursoRepository cursoRepository;
  private ProfessorRepository professorRepository;
  private AlunoRepository alunoRepository;
  private AdministradorRepository administradorRepository;

  public CadastroService(
      CursoRepository cursoRepository,
      ProfessorRepository professorRepository,
      AlunoRepository alunoRepository,
      AdministradorRepository administradorRepository) {
    this.cursoRepository = cursoRepository;
    this.professorRepository = professorRepository;
    this.alunoRepository = alunoRepository;
    this.administradorRepository = administradorRepository;
  }

  public CursoPresencial cadastrarCursoPresencial(
      String nome, String codigo, double cargaHoraria, String salaDeAula) {
    if (cursoRepository.buscarPorCodigo(codigo) != null) {
      System.out.println("Erro: já existe um curso com o código " + codigo + ".");
      return null;
    }
    CursoPresencial curso = new CursoPresencial(nome, codigo, cargaHoraria, salaDeAula);
    cursoRepository.adicionar(curso);
    return curso;
  }

  public CursoEAD cadastrarCursoEAD(
      String nome, String codigo, double cargaHoraria, String plataforma) {
    if (cursoRepository.buscarPorCodigo(codigo) != null) {
      System.out.println("Erro: já existe um curso com o código " + codigo + ".");
      return null;
    }
    CursoEAD curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
    cursoRepository.adicionar(curso);
    return curso;
  }

  public Professor cadastrarProfessor(
      String nome, String especialidade, String registro, String login, String senha) {
    if (professorRepository.buscarPorRegistro(registro) != null) {
      System.out.println("Erro: já existe um professor com o registro " + registro + ".");
      return null;
    }
    Professor professor = new Professor(nome, especialidade, registro, login, senha);
    professorRepository.adicionar(professor);
    return professor;
  }

  public Aluno cadastrarAluno(
      String nome, String matricula, String codigoCurso, String login, String senha) {
    if (alunoRepository.buscarPorMatricula(matricula) != null) {
      System.out.println("Erro: já existe um aluno com a matrícula " + matricula + ".");
      return null;
    }
    Curso curso = cursoRepository.buscarPorCodigo(codigoCurso);
    if (curso == null) {
      System.out.println("Erro: curso com código " + codigoCurso + " não encontrado.");
      return null;
    }
    Aluno aluno = new Aluno(nome, matricula, curso, login, senha);
    alunoRepository.adicionar(aluno);
    return aluno;
  }

  public Administrador cadastrarAdministrador(
      String nome, String login, String senha, String cargo) {
    if (administradorRepository.buscarPorLogin(login) != null) {
      System.out.println("Erro: já existe um administrador com o login " + login + ".");
      return null;
    }
    Administrador admin = new Administrador(nome, login, senha, cargo);
    administradorRepository.adicionar(admin);
    return admin;
  }

  public List<Curso> listarCursos() {
    return cursoRepository.listarTodos();
  }

  public List<Professor> listarProfessores() {
    return professorRepository.listarTodos();
  }

  public List<Aluno> listarAlunos() {
    return alunoRepository.listarTodos();
  }

  public List<Administrador> listarAdministradores() {
    return administradorRepository.listarTodos();
  }
}
