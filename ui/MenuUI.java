package ui;

import java.util.Scanner;
import model.Administrador;
import model.Aluno;
import model.Avaliacao;
import model.Curso;
import model.CursoEAD;
import model.CursoPresencial;
import model.Professor;
import model.Turma;
import model.Usuario;
import service.AutenticacaoService;
import service.CadastroService;
import service.RelatorioService;
import service.TurmaService;

public class MenuUI {
  private Scanner scanner;
  private CadastroService cadastroService;
  private TurmaService turmaService;
  private AutenticacaoService autenticacaoService;
  private RelatorioService relatorioService;

  public MenuUI(
      CadastroService cadastroService,
      TurmaService turmaService,
      AutenticacaoService autenticacaoService,
      RelatorioService relatorioService) {
    this.scanner = new Scanner(System.in);
    this.cadastroService = cadastroService;
    this.turmaService = turmaService;
    this.autenticacaoService = autenticacaoService;
    this.relatorioService = relatorioService;
  }

  public void iniciar() {
    int opcao = -1;
    while (opcao != 0) {
      exibirMenuPrincipal();
      opcao = lerInteiro("Escolha uma opção: ");

      switch (opcao) {
        case 1:
          menuCadastrarCurso();
          break;
        case 2:
          menuCadastrarProfessor();
          break;
        case 3:
          menuCadastrarAluno();
          break;
        case 4:
          menuCadastrarAdministrador();
          break;
        case 5:
          menuGerenciarTurmas();
          break;
        case 6:
          menuRegistrarAvaliacao();
          break;
        case 7:
          menuAutenticacao();
          break;
        case 8:
          menuRelatorios();
          break;
        case 9:
          executarCenariosDeTeste();
          break;
        case 0:
          System.out.println("Encerrando o Sistema EduConnect. Até logo!");
          break;
        default:
          System.out.println("Opção inválida! Tente novamente.");
      }
    }
  }

  private void exibirMenuPrincipal() {
    System.out.println("\n==========================================");
    System.out.println("   EDUCONNECT - GESTÃO EDUCACIONAL (SGE)  ");
    System.out.println("==========================================");
    System.out.println("1 - Cadastrar Curso (Presencial / EAD)");
    System.out.println("2 - Cadastrar Professor");
    System.out.println("3 - Cadastrar Aluno");
    System.out.println("4 - Cadastrar Administrador");
    System.out.println("5 - Gerenciar Turmas (Criar / Matricular / Remover)");
    System.out.println("6 - Registrar Avaliação");
    System.out.println("7 - Testar Autenticação (Login)");
    System.out.println("8 - Gerar Relatórios");
    System.out.println("9 - Executar Cenários de Teste (Sucesso e Falha)");
    System.out.println("0 - Sair");
  }

  private void menuCadastrarCurso() {
    System.out.println("\n--- Cadastrar Curso ---");
    System.out.println("1 - Curso Presencial");
    System.out.println("2 - Curso EAD");
    int tipo = lerInteiro("Tipo de curso: ");

    String nome = lerTexto("Nome do curso: ");
    String codigo = lerTexto("Código do curso: ");
    double cargaHoraria = lerDouble("Carga horária (horas): ");

    if (tipo == 1) {
      String sala = lerTexto("Sala de aula: ");
      CursoPresencial curso = cadastroService.cadastrarCursoPresencial(nome, codigo, cargaHoraria, sala);
      if (curso != null) {
        System.out.println("Curso cadastrado: " + curso.detalharCurso());
      }
    } else if (tipo == 2) {
      String plataforma = lerTexto("Plataforma virtual: ");
      CursoEAD curso = cadastroService.cadastrarCursoEAD(nome, codigo, cargaHoraria, plataforma);
      if (curso != null) {
        System.out.println("Curso cadastrado: " + curso.detalharCurso());
      }
    } else {
      System.out.println("Tipo de curso inválido.");
    }
  }

  private void menuCadastrarProfessor() {
    System.out.println("\n--- Cadastrar Professor ---");
    String nome = lerTexto("Nome: ");
    String especialidade = lerTexto("Especialidade: ");
    String registro = lerTexto("Registro: ");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    Professor professor = cadastroService.cadastrarProfessor(nome, especialidade, registro, login, senha);
    if (professor != null) {
      System.out.println("Professor cadastrado: " + professor);
    }
  }

  private void menuCadastrarAluno() {
    System.out.println("\n--- Cadastrar Aluno ---");
    relatorioService.gerarRelatorioCursos();
    String nome = lerTexto("Nome: ");
    String matricula = lerTexto("Matrícula: ");
    String codigoCurso = lerTexto("Código do curso: ");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    Aluno aluno = cadastroService.cadastrarAluno(nome, matricula, codigoCurso, login, senha);
    if (aluno != null) {
      System.out.println("Aluno cadastrado: " + aluno);
    }
  }

  private void menuCadastrarAdministrador() {
    System.out.println("\n--- Cadastrar Administrador ---");
    String nome = lerTexto("Nome: ");
    String cargo = lerTexto("Cargo: ");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    Administrador admin = cadastroService.cadastrarAdministrador(nome, login, senha, cargo);
    if (admin != null) {
      System.out.println("Administrador cadastrado: " + admin);
    }
  }

  private void menuGerenciarTurmas() {
    System.out.println("\n--- Gerenciar Turmas ---");
    System.out.println("1 - Criar Turma");
    System.out.println("2 - Matricular Aluno em Turma");
    System.out.println("3 - Remover Aluno de Turma");
    System.out.println("4 - Ver Resumo de uma Turma");
    int opcao = lerInteiro("Opção: ");

    if (opcao == 1) {
      relatorioService.gerarRelatorioProfessores();
      relatorioService.gerarRelatorioCursos();
      String codigoTurma = lerTexto("Código da turma: ");
      String registroProf = lerTexto("Registro do professor: ");
      String codigoCurso = lerTexto("Código do curso: ");
      Turma turma = turmaService.criarTurma(codigoTurma, registroProf, codigoCurso);
      if (turma != null) {
        System.out.println("Turma criada com sucesso!\n" + turma);
      }
    } else if (opcao == 2) {
      String codigoTurma = lerTexto("Código da turma: ");
      String matricula = lerTexto("Matrícula do aluno: ");
      if (turmaService.matricularAluno(codigoTurma, matricula)) {
        System.out.println("Aluno matriculado com sucesso!");
      }
    } else if (opcao == 3) {
      String codigoTurma = lerTexto("Código da turma: ");
      String matricula = lerTexto("Matrícula do aluno: ");
      if (turmaService.removerAluno(codigoTurma, matricula)) {
        System.out.println("Aluno removido da turma.");
      } else {
        System.out.println("Não foi possível remover o aluno.");
      }
    } else if (opcao == 4) {
      String codigoTurma = lerTexto("Código da turma: ");
      Turma turma = turmaService.buscarTurma(codigoTurma);
      if (turma != null) {
        System.out.println("\n" + turma);
      } else {
        System.out.println("Turma não encontrada.");
      }
    } else {
      System.out.println("Opção inválida.");
    }
  }

  private void menuRegistrarAvaliacao() {
    System.out.println("\n--- Registrar Avaliação ---");
    String codigoTurma = lerTexto("Código da turma: ");
    String matricula = lerTexto("Matrícula do aluno: ");
    String descricao = lerTexto("Descrição (ex: Prova 1): ");
    double nota = lerDouble("Nota (0 a 10): ");

    Avaliacao avaliacao = turmaService.registrarAvaliacao(codigoTurma, matricula, descricao, nota);
    if (avaliacao != null) {
      System.out.println("Avaliação registrada: " + avaliacao);
    }
  }

  private void menuAutenticacao() {
    System.out.println("\n--- Autenticação no Sistema ---");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    Usuario usuario = autenticacaoService.autenticar(login, senha);
    if (usuario != null) {
      System.out.println("Acesso permitido! Bem-vindo(a), " + usuario.getNome()
          + " (" + usuario.getClass().getSimpleName() + ").");
    } else {
      System.out.println("Acesso negado! Login ou senha inválidos.");
    }
  }

  private void menuRelatorios() {
    int opcao = -1;
    while (opcao != 0) {
      System.out.println("\n--- Menu de Relatórios (em sequência) ---");
      System.out.println("1 - Relatório de Alunos");
      System.out.println("2 - Relatório de Professores");
      System.out.println("3 - Relatório de Cursos");
      System.out.println("4 - Relatório de Turmas");
      System.out.println("5 - Relatório Geral (Todos)");
      System.out.println("0 - Voltar ao Menu Principal");
      opcao = lerInteiro("Escolha o relatório: ");

      switch (opcao) {
        case 1:
          relatorioService.gerarRelatorioAlunos();
          break;
        case 2:
          relatorioService.gerarRelatorioProfessores();
          break;
        case 3:
          relatorioService.gerarRelatorioCursos();
          break;
        case 4:
          relatorioService.gerarRelatorioTurmas();
          break;
        case 5:
          relatorioService.gerarRelatorioGeral();
          break;
        case 0:
          break;
        default:
          System.out.println("Opção inválida!");
      }
    }
  }

  public void executarCenariosDeTeste() {
    System.out.println("\n==========================================");
    System.out.println("   TESTANDO CENÁRIOS DE SUCESSO E FALHA   ");
    System.out.println("==========================================");

    System.out.println("\n[1] Sucesso - Polimorfismo em Cursos (Presencial e EAD):");
    Curso presencial = new CursoPresencial("Engenharia de Software", "ES-99", 1800, "Bloco B - Sala 12");
    Curso ead = new CursoEAD("Banco de Dados", "BD-99", 400, "Portal EduConnect");
    System.out.println(" - " + presencial.detalharCurso());
    System.out.println(" - " + ead.detalharCurso());

    System.out.println("\n[2] Sucesso e Falha - Validação de Nota (0 a 10):");
    Aluno alunoTeste = new Aluno("Lucas Teste", "9999", presencial, "lucas.teste", "123");
    Avaliacao avTeste = new Avaliacao(alunoTeste, "Prova Teste", 7.5);
    System.out.println("Nota inicial válida: " + avTeste.getNota());
    System.out.print("Tentando atribuir 15.0 -> ");
    avTeste.atribuirNota(15.0);
    System.out.println("Nota mantida após falha: " + avTeste.getNota());

    System.out.println("\n[3] Falha - Matrícula duplicada e avaliação de aluno fora da turma:");
    Professor profTeste = new Professor("Ana Teste", "Java", "PROF-99", "ana.teste", "123");
    Turma turmaTeste = new Turma("T-99", profTeste, presencial);
    turmaTeste.adicionarAluno(alunoTeste);
    System.out.print("Tentando matricular mesmo aluno -> ");
    turmaTeste.adicionarAluno(alunoTeste);

    Aluno alunoFora = new Aluno("Carla Fora", "8888", ead, "carla", "123");
    Avaliacao avInvalida = new Avaliacao(alunoFora, "Trabalho", 9.0);
    System.out.print("Tentando avaliar aluno não matriculado -> ");
    turmaTeste.adicionarAvaliacao(avInvalida);

    System.out.println("\n[4] Sucesso e Falha - Autenticação de Perfis:");
    Administrador adminTeste = new Administrador("Marcos Admin", "admin.teste", "admin123", "Diretor");
    System.out.println("Login válido Aluno: " + alunoTeste.autenticar("lucas.teste", "123"));
    System.out.println("Login inválido Professor: " + profTeste.autenticar("ana.teste", "errada"));
    System.out.println("Login válido Admin: " + adminTeste.autenticar("admin.teste", "admin123"));
  }

  private String lerTexto(String mensagem) {
    System.out.print(mensagem);
    return scanner.nextLine();
  }

  private int lerInteiro(String mensagem) {
    while (true) {
      System.out.print(mensagem);
      String entrada = scanner.nextLine().trim();
      try {
        return Integer.parseInt(entrada);
      } catch (NumberFormatException e) {
        System.out.println("Digite um número inteiro válido.");
      }
    }
  }

  private double lerDouble(String mensagem) {
    while (true) {
      System.out.print(mensagem);
      String entrada = scanner.nextLine().trim().replace(",", ".");
      try {
        return Double.parseDouble(entrada);
      } catch (NumberFormatException e) {
        System.out.println("Digite um número decimal válido.");
      }
    }
  }
}
