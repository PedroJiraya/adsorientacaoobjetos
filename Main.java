import model.Turma;
import repository.AdministradorRepository;
import repository.AlunoRepository;
import repository.CursoRepository;
import repository.ProfessorRepository;
import repository.TurmaRepository;
import service.AutenticacaoService;
import service.CadastroService;
import service.RelatorioService;
import service.TurmaService;
import ui.MenuUI;

public class Main {
  public static void main(String[] args) {
    // Camada Repository (armazenamento em listas)
    CursoRepository cursoRepo = new CursoRepository();
    ProfessorRepository professorRepo = new ProfessorRepository();
    AlunoRepository alunoRepo = new AlunoRepository();
    AdministradorRepository adminRepo = new AdministradorRepository();
    TurmaRepository turmaRepo = new TurmaRepository();

    // Camada Service (regras de negócio)
    CadastroService cadastroService =
        new CadastroService(cursoRepo, professorRepo, alunoRepo, adminRepo);
    TurmaService turmaService =
        new TurmaService(turmaRepo, professorRepo, cursoRepo, alunoRepo);
    AutenticacaoService autenticacaoService =
        new AutenticacaoService(alunoRepo, professorRepo, adminRepo);
    RelatorioService relatorioService =
        new RelatorioService(alunoRepo, professorRepo, cursoRepo, turmaRepo);

    // Dados iniciais para facilitar testes imediatos no menu
    carregarDadosIniciais(cadastroService, turmaService);

    // Camada UI (menu interativo)
    MenuUI menu = new MenuUI(cadastroService, turmaService, autenticacaoService, relatorioService);
    menu.iniciar();
  }

  private static void carregarDadosIniciais(
      CadastroService cadastroService, TurmaService turmaService) {
    cadastroService.cadastrarCursoPresencial(
        "Análise e Desenvolvimento de Sistemas", "ADS-01", 2000, "Sala 01");
    cadastroService.cadastrarCursoEAD(
        "Sistemas de Informação", "SI-02", 2400, "Plataforma EduConnect");

    cadastroService.cadastrarProfessor(
        "Juliano", "Programação Orientada a Objetos", "PROF-101", "juliano", "prof123");

    cadastroService.cadastrarAluno(
        "Pedro Pinheiro", "2203232", "ADS-01", "pedro", "aluno123");
    cadastroService.cadastrarAluno(
        "Maria Silva", "2203233", "SI-02", "maria", "aluno123");

    cadastroService.cadastrarAdministrador(
        "Coordenação Acadêmica", "admin", "admin123", "Coordenador");

    Turma turma01 = turmaService.criarTurma("01F", "PROF-101", "ADS-01");
    if (turma01 != null) {
      turmaService.matricularAluno("01F", "2203232");
      turmaService.matricularAluno("01F", "2203233");
      turmaService.registrarAvaliacao("01F", "2203232", "Orientação a Objetos", 9.0);
    }
  }
}
