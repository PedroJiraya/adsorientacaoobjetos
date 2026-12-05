# Sistema de Gestão Educacional (SGE) - EduConnect

Este projeto foi desenvolvido em Java usando Programação Orientada a Objetos (POO) para simular um sistema acadêmico da EduConnect. A ideia foi construir o sistema aos poucos, passando pela criação das classes básicas até um menu interativo funcionando no terminal.

## O que foi feito

- **Cadastros principais:** Criei as classes de `Aluno`, `Professor` e `Curso` com validações simples para evitar dados vazios ou carga horária inválida.
- **Turmas e matrículas:** Implementei a classe `Turma` para juntar professor, curso e a lista de alunos, permitindo adicionar ou remover alunos e ver o resumo da turma.
- **Controle de notas:** Criei a classe `Avaliacao` vinculada ao aluno na turma, aceitando alterações de nota apenas pelo método `atribuirNota()` e validando valores entre `0` e `10`.
- **Tipos de cursos (Herança e Polimorfismo):** Criei `CursoPresencial` (com sala de aula) e `CursoEAD` (com plataforma virtual) herdando de `Curso`, cada um mostrando suas informações no `detalharCurso()`.
- **Login e perfis:** Criei a classe abstrata `Usuario` e a interface `Autenticacao`, aplicadas em `Aluno`, `Professor` e `Administrador`.
- **Relatórios:** Adicionei a interface `Relatavel` com o método `gerarRelatorio()` em `Aluno`, `Professor` e `Curso`, permitindo gerar relatórios individuais ou todos em sequência pelo menu.
- **Organização em camadas e menu final:** Separei o código nos pacotes `model`, `repository`, `service` e `ui`, ligados pela classe `Main`, com um menu no terminal para testar cadastros, turmas, notas, login, relatórios e cenários de sucesso/falha.

## Estrutura do projeto

- `model/` — classes do sistema, heranças e interfaces (`Aluno`, `Professor`, `Administrador`, `Curso`, `CursoPresencial`, `CursoEAD`, `Turma`, `Avaliacao`, `Usuario`, `Autenticacao`, `Relatavel`)
- `repository/` — listas em memória para guardar e buscar os dados cadastrados
- `service/` — regras do sistema (validações de cadastro, turmas, notas, autenticação e relatórios)
- `ui/` — menu interativo no console (`MenuUI`)
- `Main.java` — classe principal que junta tudo e carrega alguns dados iniciais de exemplo

## Como executar

No terminal, dentro da pasta do projeto, compile os arquivos e execute a classe `Main`:

```bash
javac -encoding UTF-8 Main.java model/*.java repository/*.java service/*.java ui/*.java
java Main
```

## Dados iniciais para teste

Ao iniciar o sistema, já existem alguns registros prontos para testar direto no menu:

- **Aluno:** login `pedro` | senha `aluno123`
- **Professor:** login `juliano` | senha `prof123`
- **Administrador:** login `admin` | senha `admin123`
- **Turma:** `01F` (com alunos matriculados e uma avaliação registrada)

Também deixei a opção **9** no menu principal para rodar automaticamente alguns testes de sucesso e falha (nota fora de 0 a 10, aluno duplicado, senha errada, etc.).
