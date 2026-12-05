package service;

import java.util.List;
import model.Aluno;
import model.Avaliacao;
import model.Curso;
import model.Professor;
import model.Turma;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;

public class TurmaService {
  private TurmaRepository turmaRepository;
  private ProfessorRepository professorRepository;
  private CursoRepository cursoRepository;
  private AlunoRepository alunoRepository;

  public TurmaService(
      TurmaRepository turmaRepository,
      ProfessorRepository professorRepository,
      CursoRepository cursoRepository,
      AlunoRepository alunoRepository) {
    this.turmaRepository = turmaRepository;
    this.professorRepository = professorRepository;
    this.cursoRepository = cursoRepository;
    this.alunoRepository = alunoRepository;
  }

  public Turma criarTurma(String codigoTurma, String registroProfessor, String codigoCurso) {
    if (turmaRepository.buscarPorCodigo(codigoTurma) != null) {
      System.out.println("Erro: já existe uma turma com o código " + codigoTurma + ".");
      return null;
    }
    Professor professor = professorRepository.buscarPorRegistro(registroProfessor);
    if (professor == null) {
      System.out.println("Erro: professor com registro " + registroProfessor + " não encontrado.");
      return null;
    }
    Curso curso = cursoRepository.buscarPorCodigo(codigoCurso);
    if (curso == null) {
      System.out.println("Erro: curso com código " + codigoCurso + " não encontrado.");
      return null;
    }
    Turma turma = new Turma(codigoTurma, professor, curso);
    turmaRepository.adicionar(turma);
    return turma;
  }

  public boolean matricularAluno(String codigoTurma, String matriculaAluno) {
    Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
    if (turma == null) {
      System.out.println("Erro: turma " + codigoTurma + " não encontrada.");
      return false;
    }
    Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);
    if (aluno == null) {
      System.out.println("Erro: aluno com matrícula " + matriculaAluno + " não encontrado.");
      return false;
    }
    return turma.adicionarAluno(aluno);
  }

  public boolean removerAluno(String codigoTurma, String matriculaAluno) {
    Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
    if (turma == null) {
      System.out.println("Erro: turma " + codigoTurma + " não encontrada.");
      return false;
    }
    Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);
    if (aluno == null) {
      System.out.println("Erro: aluno com matrícula " + matriculaAluno + " não encontrado.");
      return false;
    }
    return turma.removerAluno(aluno);
  }

  public Avaliacao registrarAvaliacao(
      String codigoTurma, String matriculaAluno, String descricao, double nota) {
    Turma turma = turmaRepository.buscarPorCodigo(codigoTurma);
    if (turma == null) {
      System.out.println("Erro: turma " + codigoTurma + " não encontrada.");
      return null;
    }
    Aluno aluno = alunoRepository.buscarPorMatricula(matriculaAluno);
    if (aluno == null) {
      System.out.println("Erro: aluno com matrícula " + matriculaAluno + " não encontrado.");
      return null;
    }
    if (nota < 0 || nota > 10) {
      System.out.println("Nota inválida! Deve ser entre 0 e 10.");
      return null;
    }
    Avaliacao avaliacao = new Avaliacao(aluno, descricao, nota);
    if (!turma.adicionarAvaliacao(avaliacao)) {
      return null;
    }
    return avaliacao;
  }

  public List<Turma> listarTurmas() {
    return turmaRepository.listarTodos();
  }

  public Turma buscarTurma(String codigoTurma) {
    return turmaRepository.buscarPorCodigo(codigoTurma);
  }
}
