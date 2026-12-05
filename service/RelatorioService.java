package service;

import java.util.ArrayList;
import java.util.List;
import model.Relatavel;
import model.Turma;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;

public class RelatorioService {
  private AlunoRepository alunoRepository;
  private ProfessorRepository professorRepository;
  private CursoRepository cursoRepository;
  private TurmaRepository turmaRepository;

  public RelatorioService(
      AlunoRepository alunoRepository,
      ProfessorRepository professorRepository,
      CursoRepository cursoRepository,
      TurmaRepository turmaRepository) {
    this.alunoRepository = alunoRepository;
    this.professorRepository = professorRepository;
    this.cursoRepository = cursoRepository;
    this.turmaRepository = turmaRepository;
  }

  public void exibirRelatorios(List<Relatavel> itens, String titulo) {
    System.out.println("\n=== " + titulo + " ===");
    if (itens.isEmpty()) {
      System.out.println("Nenhum registro encontrado.");
      return;
    }
    for (Relatavel item : itens) {
      System.out.println(item.gerarRelatorio());
    }
  }

  public void gerarRelatorioAlunos() {
    List<Relatavel> lista = new ArrayList<Relatavel>(alunoRepository.listarTodos());
    exibirRelatorios(lista, "RELATÓRIO DE ALUNOS");
  }

  public void gerarRelatorioProfessores() {
    List<Relatavel> lista = new ArrayList<Relatavel>(professorRepository.listarTodos());
    exibirRelatorios(lista, "RELATÓRIO DE PROFESSORES");
  }

  public void gerarRelatorioCursos() {
    List<Relatavel> lista = new ArrayList<Relatavel>(cursoRepository.listarTodos());
    exibirRelatorios(lista, "RELATÓRIO DE CURSOS");
  }

  public void gerarRelatorioTurmas() {
    System.out.println("\n=== RELATÓRIO DE TURMAS ===");
    List<Turma> turmas = turmaRepository.listarTodos();
    if (turmas.isEmpty()) {
      System.out.println("Nenhuma turma cadastrada.");
      return;
    }
    for (Turma turma : turmas) {
      System.out.println(turma);
    }
  }

  public void gerarRelatorioGeral() {
    List<Relatavel> todos = new ArrayList<>();
    todos.addAll(cursoRepository.listarTodos());
    todos.addAll(professorRepository.listarTodos());
    todos.addAll(alunoRepository.listarTodos());

    exibirRelatorios(todos, "RELATÓRIO GERAL (CURSOS, PROFESSORES E ALUNOS)");
    gerarRelatorioTurmas();
  }
}
