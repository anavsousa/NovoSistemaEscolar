package br.com.sistemaescola;

import br.com.sistemaescola.DAO.*;
import br.com.sistemaescola.Factory.*;
import br.com.sistemaescola.Model.*;
import br.com.sistemaescola.util.JPAUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Classe Principal do Sistema Escolar
 * Menu estruturado com 3 níveis de acesso: ADMIN, PROFESSOR, ALUNO
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Pessoa usuarioLogado = null;
    private static String tipoUsuario = null;
    
    // DAOs (Singleton Pattern)
    private static AlunoDAO alunoDAO = AlunoDAO.getInstance();
    private static ProfessorDAO professorDAO = ProfessorDAO.getInstance();
    private static FuncionarioDAO funcionarioDAO = FuncionarioDAO.getInstance();
    private static DisciplinaDAO disciplinaDAO = DisciplinaDAO.getInstance();
    private static TurmaDAO turmaDAO = TurmaDAO.getInstance();
    private static MensalidadeDAO mensalidadeDAO = MensalidadeDAO.getInstance();
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTÃO ESCOLAR - v1.0    ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        try {
            boolean sistemaAtivo = true;
            
            while (sistemaAtivo) {
                if (usuarioLogado == null) {
                    sistemaAtivo = menuLogin();
                } else {
                    switch (tipoUsuario) {
                        case "ADMIN":
                            menuAdministrador();
                            break;
                        case "PROFESSOR":
                            menuProfessor();
                            break;
                        case "ALUNO":
                            menuAluno();
                            break;
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("Erro no sistema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JPAUtil.close();
            scanner.close();
            System.out.println("\n👋 Sistema encerrado. Até logo!");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // MENU DE LOGIN
    // ═══════════════════════════════════════════════════════════════
    
    private static boolean menuLogin() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            LOGIN DO SISTEMA            ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Login como ADMINISTRADOR");
        System.out.println("2. Login como PROFESSOR");
        System.out.println("3. Login como ALUNO");
        System.out.println("0. Sair do Sistema");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1:
                return fazerLoginAdmin();
            case 2:
                return fazerLoginProfessor();
            case 3:
                return fazerLoginAluno();
            case 0:
                return false;
            default:
                System.out.println("Opção inválida!");
                return true;
        }
    }
    
    private static boolean fazerLoginAdmin() {
        System.out.println("\n🔐 LOGIN ADMINISTRATIVO");
        System.out.print("Usuário: ");
        String usuario = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        
        // Usuário admin padrão (hardcoded)
        if (usuario.equals("admin") && senha.equals("admin")) {
            // Criar um funcionário temporário para o admin padrão
            Funcionario adminPadrao = new Funcionario();
            adminPadrao.setNome("Administrador do Sistema");
            adminPadrao.setCargo("Administrador");
            adminPadrao.setUsuario("admin");
            
            usuarioLogado = adminPadrao;
            tipoUsuario = "ADMIN";
            System.out.println("\nLogin realizado com sucesso!");
            System.out.println("Bem-vindo(a), Administrador do Sistema - Administrador");
            return true;
        }
        
        // Verificar funcionários cadastrados no banco
        List<Funcionario> funcionarios = funcionarioDAO.buscarTodos();
        for (Funcionario func : funcionarios) {
            if (func.getUsuario().equals(usuario) && func.getSenha().equals(senha)) {
                usuarioLogado = func;
                tipoUsuario = "ADMIN";
                System.out.println("\nLogin realizado com sucesso!");
                System.out.println("Bem-vindo(a), " + func.getNome() + " - " + func.getCargo());
                return true;
            }
        }
        
        System.out.println("Usuário ou senha incorretos!");
        return true;
    }
    
    private static boolean fazerLoginProfessor() {
        System.out.println("\n🔐 LOGIN PROFESSOR");
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("ID Professor: ");
        String idProfessor = scanner.nextLine();
        
        List<Professor> professores = professorDAO.buscarTodos();
        for (Professor prof : professores) {
            if (prof.getCpf().equals(cpf) && prof.getIdProfessor().equals(idProfessor)) {
                usuarioLogado = prof;
                tipoUsuario = "PROFESSOR";
                System.out.println("\nLogin realizado com sucesso!");
                System.out.println("Bem-vindo(a), Prof. " + prof.getNome());
                return true;
            }
        }
        
        System.out.println("CPF ou ID incorretos!");
        return true;
    }
    
    private static boolean fazerLoginAluno() {
        System.out.println("\n🔐 LOGIN ALUNO");
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        
        List<Aluno> alunos = alunoDAO.buscarTodos();
        for (Aluno aluno : alunos) {
            if (aluno.getCpf().equals(cpf) && aluno.getMatricula().equals(matricula)) {
                usuarioLogado = aluno;
                tipoUsuario = "ALUNO";
                System.out.println("\nLogin realizado com sucesso!");
                System.out.println("Bem-vindo(a), " + aluno.getNome());
                return true;
            }
        }
        
        System.out.println("CPF ou matrícula incorretos!");
        return true;
    }
    
    // ═══════════════════════════════════════════════════════════════
    // MENU ADMINISTRADOR (ACESSO TOTAL)
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuAdministrador() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        MENU ADMINISTRADOR              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Gerenciar Alunos");
        System.out.println("2. Gerenciar Professores");
        System.out.println("3. Gerenciar Funcionários");
        System.out.println("4. Gerenciar Disciplinas");
        System.out.println("5. Gerenciar Turmas");
        System.out.println("6. Gerenciar Mensalidades");
        System.out.println("7. Relatórios Gerais");
        System.out.println("8. Meus Dados");
        System.out.println("0. Logout");
        System.out.print("\nEscolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: menuGerenciarAlunos(); break;
            case 2: menuGerenciarProfessores(); break;
            case 3: menuGerenciarFuncionarios(); break;
            case 4: menuGerenciarDisciplinas(); break;
            case 5: menuGerenciarTurmas(); break;
            case 6: menuGerenciarMensalidades(); break;
            case 7: menuRelatoriosGerais(); break;
            case 8: visualizarMeusDados(); break;
            case 0: 
                usuarioLogado = null;
                tipoUsuario = null;
                System.out.println("Logout realizado!");
                break;
            default: System.out.println("Opção inválida!");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // MENU PROFESSOR (ACESSO RESTRITO - SUAS TURMAS)
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuProfessor() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          MENU PROFESSOR                ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Minhas Turmas");
        System.out.println("2. Alunos das Minhas Turmas");
        System.out.println("3. Lançar Notas");
        System.out.println("4. Criar Avaliação");
        System.out.println("5. Consultar Boletins");
        System.out.println("6. Meus Dados");
        System.out.println("0. Logout");
        System.out.print("\nEscolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: visualizarMinhasTurmasProfessor(); break;
            case 2: visualizarAlunosDasTurmas(); break;
            case 3: lancarNotasProfessor(); break;
            case 4: criarAvaliacaoProfessor(); break;
            case 5: consultarBoletinsProfessor(); break;
            case 6: visualizarMeusDados(); break;
            case 0:
                usuarioLogado = null;
                tipoUsuario = null;
                System.out.println("Logout realizado!");
                break;
            default: System.out.println("Opção inválida!");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // MENU ALUNO (ACESSO RESTRITO - APENAS SEUS DADOS)
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuAluno() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            MENU ALUNO                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Minhas Disciplinas");
        System.out.println("2. Meu Boletim");
        System.out.println("3. Minhas Mensalidades");
        System.out.println("4. Matrícula em Disciplina");
        System.out.println("5. Inscrição em Exame");
        System.out.println("6. Meus Dados");
        System.out.println("0. Logout");
        System.out.print("\nEscolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: visualizarMinhasDisciplinas(); break;
            case 2: visualizarMeuBoletim(); break;
            case 3: visualizarMinhasMensalidades(); break;
            case 4: realizarMatriculaEmDisciplina(); break;
            case 5: realizarInscricaoExame(); break;
            case 6: visualizarMeusDados(); break;
            case 0:
                usuarioLogado = null;
                tipoUsuario = null;
                System.out.println("Logout realizado!");
                break;
            default: System.out.println("Opção inválida!");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR ALUNOS
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarAlunos() {
        System.out.println("\n═══ GERENCIAR ALUNOS ═══");
        System.out.println("1. Cadastrar Aluno");
        System.out.println("2. Listar Todos os Alunos");
        System.out.println("3. Buscar Aluno");
        System.out.println("4. Editar Aluno");
        System.out.println("5. Excluir Aluno");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: cadastrarAluno(); break;
            case 2: listarTodosAlunos(); break;
            case 3: buscarAluno(); break;
            case 4: editarAluno(); break;
            case 5: excluirAluno(); break;
        }
    }
    
    private static void cadastrarAluno() {
        System.out.println("\n📝 CADASTRAR ALUNO");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Data de Nascimento (dd/mm/aaaa): ");
        String dataNascimento = scanner.nextLine();
        System.out.print("UF Nascimento: ");
        String ufrNascimento = scanner.nextLine();
        System.out.print("Local Nascimento: ");
        String localNascimento = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Ano de Ingresso: ");
        String anoIngresso = scanner.nextLine();
        System.out.print("Série: ");
        String serie = scanner.nextLine();
        
        // Criar endereço
        System.out.print("País: ");
        double pais = lerDouble();
        System.out.print("UF: ");
        double uf = lerDouble();
        
        Endereco endereco = EnderecoFactory.criarEndereco(pais, uf);
        
        Aluno aluno = PessoaFactory.criarAluno(nome, cpf, dataNascimento, endereco, 
                                                ufrNascimento, localNascimento, matricula, 
                                                anoIngresso, serie);
        
        alunoDAO.inserir(aluno);
        System.out.println("Aluno cadastrado com sucesso! ID: " + aluno.getId());
    }
    
    private static void listarTodosAlunos() {
        System.out.println("\n📚 LISTA DE ALUNOS");
        List<Aluno> alunos = alunoDAO.buscarTodos();
        
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-30s %-15s %-15s %-10s %-10s%n", 
                            "ID", "Nome", "CPF", "Matrícula", "Série", "Ano Ingresso");
            System.out.println("═".repeat(100));
            
            for (Aluno aluno : alunos) {
                System.out.printf("%-5d %-30s %-15s %-15s %-10s %-10s%n",
                                aluno.getId(),
                                aluno.getNome(),
                                aluno.getCpf(),
                                aluno.getMatricula(),
                                aluno.getSerie(),
                                aluno.getAnoIngresso());
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void buscarAluno() {
        System.out.print("\nDigite o ID do aluno: ");
        Long id = lerLong();
        
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno != null) {
            exibirDetalhesAluno(aluno);
        } else {
            System.out.println("Aluno não encontrado!");
        }
    }
    
    private static void exibirDetalhesAluno(Aluno aluno) {
        System.out.println("\n═══ DETALHES DO ALUNO ═══");
        System.out.println("ID: " + aluno.getId());
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("Data Nascimento: " + aluno.getDataNascimento());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Série: " + aluno.getSerie());
        System.out.println("Ano Ingresso: " + aluno.getAnoIngresso());
        System.out.println("Local Nascimento: " + aluno.getLocalnascimento());
        System.out.println("UF Nascimento: " + aluno.getUfrNascimento());
    }
    
    private static void editarAluno() {
        System.out.print("\nDigite o ID do aluno a editar: ");
        Long id = lerLong();
        
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        System.out.println("\nDeixe em branco para manter o valor atual.");
        
        System.out.print("Nome [" + aluno.getNome() + "]: ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) aluno.setNome(nome);
        
        System.out.print("Série [" + aluno.getSerie() + "]: ");
        String serie = scanner.nextLine();
        if (!serie.isEmpty()) aluno.setSerie(serie);
        
        alunoDAO.atualizar(aluno);
        System.out.println("Aluno atualizado com sucesso!");
    }
    
    private static void excluirAluno() {
        System.out.print("\nDigite o ID do aluno a excluir: ");
        Long id = lerLong();
        
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        System.out.print("Confirma a exclusão de " + aluno.getNome() + "? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            alunoDAO.deletar(aluno);
            System.out.println("Aluno excluído com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR PROFESSORES
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarProfessores() {
        System.out.println("\n═══ GERENCIAR PROFESSORES ═══");
        System.out.println("1. Cadastrar Professor");
        System.out.println("2. Listar Todos os Professores");
        System.out.println("3. Buscar Professor");
        System.out.println("4. Editar Professor");
        System.out.println("5. Excluir Professor");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: cadastrarProfessor(); break;
            case 2: listarTodosProfessores(); break;
            case 3: buscarProfessor(); break;
            case 4: editarProfessor(); break;
            case 5: excluirProfessor(); break;
        }
    }
    
    private static void cadastrarProfessor() {
        System.out.println("\n📝 CADASTRAR PROFESSOR");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Data de Nascimento (dd/mm/aaaa): ");
        String dataNascimento = scanner.nextLine();
        System.out.print("UF Nascimento: ");
        String ufrNascimento = scanner.nextLine();
        System.out.print("Local Nascimento: ");
        String localNascimento = scanner.nextLine();
        System.out.print("ID Professor: ");
        String idProfessor = scanner.nextLine();
        System.out.print("Formação: ");
        String formacao = scanner.nextLine();
        System.out.print("Salário: ");
        String salario = scanner.nextLine();
        System.out.print("Disciplina Lecionada: ");
        String disciplinaLecionada = scanner.nextLine();
        
        // Criar endereço
        System.out.print("País: ");
        double pais = lerDouble();
        System.out.print("UF: ");
        double uf = lerDouble();
        
        Endereco endereco = EnderecoFactory.criarEndereco(pais, uf);
        
        Professor professor = PessoaFactory.criarProfessor(nome, cpf, dataNascimento, endereco,
                                                            ufrNascimento, localNascimento, idProfessor,
                                                            formacao, salario, disciplinaLecionada);
        
        professorDAO.inserir(professor);
        System.out.println("Professor cadastrado com sucesso! ID: " + professor.getId());
    }
    
    private static void listarTodosProfessores() {
        System.out.println("\n👨‍🏫 LISTA DE PROFESSORES");
        List<Professor> professores = professorDAO.buscarTodos();
        
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-30s %-15s %-20s %-20s%n",
                            "ID", "Nome", "ID Prof.", "Formação", "Disciplina");
            System.out.println("═".repeat(100));
            
            for (Professor prof : professores) {
                System.out.printf("%-5d %-30s %-15s %-20s %-20s%n",
                                prof.getId(),
                                prof.getNome(),
                                prof.getIdProfessor(),
                                prof.getFormacao(),
                                prof.getDisciplinaLecionada());
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void buscarProfessor() {
        System.out.print("\nDigite o ID do professor: ");
        Long id = lerLong();
        
        Professor prof = professorDAO.buscarPorId(id);
        if (prof != null) {
            System.out.println("\n═══ DETALHES DO PROFESSOR ═══");
            System.out.println("ID: " + prof.getId());
            System.out.println("Nome: " + prof.getNome());
            System.out.println("CPF: " + prof.getCpf());
            System.out.println("ID Professor: " + prof.getIdProfessor());
            System.out.println("Formação: " + prof.getFormacao());
            System.out.println("Salário: " + prof.getSalario());
            System.out.println("Disciplina: " + prof.getDisciplinaLecionada());
        } else {
            System.out.println("Professor não encontrado!");
        }
    }
    
    private static void editarProfessor() {
        System.out.print("\nDigite o ID do professor a editar: ");
        Long id = lerLong();
        
        Professor prof = professorDAO.buscarPorId(id);
        if (prof == null) {
            System.out.println("Professor não encontrado!");
            return;
        }
        
        System.out.println("\nDeixe em branco para manter o valor atual.");
        
        System.out.print("Formação [" + prof.getFormacao() + "]: ");
        String formacao = scanner.nextLine();
        if (!formacao.isEmpty()) prof.setFormacao(formacao);
        
        System.out.print("Salário [" + prof.getSalario() + "]: ");
        String salario = scanner.nextLine();
        if (!salario.isEmpty()) prof.setSalario(salario);
        
        professorDAO.atualizar(prof);
        System.out.println("Professor atualizado com sucesso!");
    }
    
    private static void excluirProfessor() {
        System.out.print("\nDigite o ID do professor a excluir: ");
        Long id = lerLong();
        
        Professor prof = professorDAO.buscarPorId(id);
        if (prof == null) {
            System.out.println("Professor não encontrado!");
            return;
        }
        
        System.out.print("Confirma a exclusão de " + prof.getNome() + "? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            professorDAO.deletar(prof);
            System.out.println("Professor excluído com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR FUNCIONÁRIOS
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarFuncionarios() {
        System.out.println("\n═══ GERENCIAR FUNCIONÁRIOS ═══");
        System.out.println("1. Cadastrar Funcionário");
        System.out.println("2. Listar Todos os Funcionários");
        System.out.println("3. Buscar Funcionário");
        System.out.println("4. Editar Funcionário");
        System.out.println("5. Excluir Funcionário");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: cadastrarFuncionario(); break;
            case 2: listarTodosFuncionarios(); break;
            case 3: buscarFuncionario(); break;
            case 4: editarFuncionario(); break;
            case 5: excluirFuncionario(); break;
        }
    }
    
    private static void cadastrarFuncionario() {
        System.out.println("\n📝 CADASTRAR FUNCIONÁRIO");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Data de Nascimento (dd/mm/aaaa): ");
        String dataNascimento = scanner.nextLine();
        System.out.print("UF Nascimento: ");
        String ufrNascimento = scanner.nextLine();
        System.out.print("Local Nascimento: ");
        String localNascimento = scanner.nextLine();
        System.out.print("ID Funcionário: ");
        String idFuncionario = scanner.nextLine();
        System.out.print("Salário: ");
        Double salario = lerDouble();
        System.out.print("Usuário (login): ");
        String usuario = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();
        
        // Criar endereço
        System.out.print("País: ");
        double pais = lerDouble();
        System.out.print("UF: ");
        double uf = lerDouble();
        
        Endereco endereco = EnderecoFactory.criarEndereco(pais, uf);
        
        Funcionario func = PessoaFactory.criarFuncionario(nome, cpf, dataNascimento, endereco,
                                                          ufrNascimento, localNascimento, idFuncionario,
                                                          salario, usuario, cargo, senha);
        
        funcionarioDAO.inserir(func);
        System.out.println("Funcionário cadastrado com sucesso! ID: " + func.getId());
    }
    
    private static void listarTodosFuncionarios() {
        System.out.println("\n👔 LISTA DE FUNCIONÁRIOS");
        List<Funcionario> funcionarios = funcionarioDAO.buscarTodos();
        
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-30s %-15s %-20s %-15s%n",
                            "ID", "Nome", "ID Func.", "Cargo", "Usuário");
            System.out.println("═".repeat(100));
            
            for (Funcionario func : funcionarios) {
                System.out.printf("%-5d %-30s %-15s %-20s %-15s%n",
                                func.getId(),
                                func.getNome(),
                                func.getIdFuncionario(),
                                func.getCargo(),
                                func.getUsuario());
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void buscarFuncionario() {
        System.out.print("\nDigite o ID do funcionário: ");
        Long id = lerLong();
        
        Funcionario func = funcionarioDAO.buscarPorId(id);
        if (func != null) {
            System.out.println("\n═══ DETALHES DO FUNCIONÁRIO ═══");
            System.out.println("ID: " + func.getId());
            System.out.println("Nome: " + func.getNome());
            System.out.println("CPF: " + func.getCpf());
            System.out.println("ID Funcionário: " + func.getIdFuncionario());
            System.out.println("Cargo: " + func.getCargo());
            System.out.println("Salário: R$ " + func.getSalario());
            System.out.println("Usuário: " + func.getUsuario());
        } else {
            System.out.println("Funcionário não encontrado!");
        }
    }
    
    private static void editarFuncionario() {
        System.out.print("\nDigite o ID do funcionário a editar: ");
        Long id = lerLong();
        
        Funcionario func = funcionarioDAO.buscarPorId(id);
        if (func == null) {
            System.out.println("Funcionário não encontrado!");
            return;
        }
        
        System.out.println("\nDeixe em branco para manter o valor atual.");
        
        System.out.print("Cargo [" + func.getCargo() + "]: ");
        String cargo = scanner.nextLine();
        if (!cargo.isEmpty()) func.setCargo(cargo);
        
        System.out.print("Nova senha (deixe em branco para não alterar): ");
        String senha = scanner.nextLine();
        if (!senha.isEmpty()) func.setSenha(senha);
        
        funcionarioDAO.atualizar(func);
        System.out.println("Funcionário atualizado com sucesso!");
    }
    
    private static void excluirFuncionario() {
        System.out.print("\nDigite o ID do funcionário a excluir: ");
        Long id = lerLong();
        
        Funcionario func = funcionarioDAO.buscarPorId(id);
        if (func == null) {
            System.out.println("Funcionário não encontrado!");
            return;
        }
        
        System.out.print("Confirma a exclusão de " + func.getNome() + "? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            funcionarioDAO.deletar(func);
            System.out.println("Funcionário excluído com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR DISCIPLINAS
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarDisciplinas() {
        System.out.println("\n═══ GERENCIAR DISCIPLINAS ═══");
        System.out.println("1. Cadastrar Disciplina");
        System.out.println("2. Listar Todas as Disciplinas");
        System.out.println("3. Buscar Disciplina");
        System.out.println("4. Editar Disciplina");
        System.out.println("5. Excluir Disciplina");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: cadastrarDisciplina(); break;
            case 2: listarTodasDisciplinas(); break;
            case 3: buscarDisciplina(); break;
            case 4: editarDisciplina(); break;
            case 5: excluirDisciplina(); break;
        }
    }
    
    private static void cadastrarDisciplina() {
        System.out.println("\n📝 CADASTRAR DISCIPLINA");
        
        System.out.print("Nome da Disciplina: ");
        String nome = scanner.nextLine();
        System.out.print("Código da Disciplina: ");
        int codigo = lerInt();
        
        Disciplina disciplina = AcademicoFactory.criarDisciplina(nome, codigo);
        
        disciplinaDAO.inserir(disciplina);
        System.out.println("Disciplina cadastrada com sucesso! ID: " + disciplina.getId());
    }
    
    private static void listarTodasDisciplinas() {
        System.out.println("\n📖 LISTA DE DISCIPLINAS");
        List<Disciplina> disciplinas = disciplinaDAO.buscarTodos();
        
        if (disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
        } else {
            System.out.println("═".repeat(80));
            System.out.printf("%-5s %-10s %-50s%n", "ID", "Código", "Nome");
            System.out.println("═".repeat(80));
            
            for (Disciplina disc : disciplinas) {
                System.out.printf("%-5d %-10d %-50s%n",
                                disc.getId(),
                                disc.getCodigoDisciplina(),
                                disc.getNome());
            }
            System.out.println("═".repeat(80));
        }
    }
    
    private static void buscarDisciplina() {
        System.out.print("\nDigite o ID da disciplina: ");
        Long id = lerLong();
        
        Disciplina disc = disciplinaDAO.buscarPorId(id);
        if (disc != null) {
            System.out.println("\n═══ DETALHES DA DISCIPLINA ═══");
            System.out.println("ID: " + disc.getId());
            System.out.println("Nome: " + disc.getNome());
            System.out.println("Código: " + disc.getCodigoDisciplina());
        } else {
            System.out.println("Disciplina não encontrada!");
        }
    }
    
    private static void editarDisciplina() {
        System.out.print("\nDigite o ID da disciplina a editar: ");
        Long id = lerLong();
        
        Disciplina disc = disciplinaDAO.buscarPorId(id);
        if (disc == null) {
            System.out.println("Disciplina não encontrada!");
            return;
        }
        
        System.out.println("\nDeixe em branco para manter o valor atual.");
        
        System.out.print("Nome [" + disc.getNome() + "]: ");
        String nome = scanner.nextLine();
        if (!nome.isEmpty()) disc.setNome(nome);
        
        disciplinaDAO.atualizar(disc);
        System.out.println("Disciplina atualizada com sucesso!");
    }
    
    private static void excluirDisciplina() {
        System.out.print("\nDigite o ID da disciplina a excluir: ");
        Long id = lerLong();
        
        Disciplina disc = disciplinaDAO.buscarPorId(id);
        if (disc == null) {
            System.out.println("Disciplina não encontrada!");
            return;
        }
        
        System.out.print("Confirma a exclusão de " + disc.getNome() + "? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            disciplinaDAO.deletar(disc);
            System.out.println("Disciplina excluída com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR TURMAS
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarTurmas() {
        System.out.println("\n═══ GERENCIAR TURMAS ═══");
        System.out.println("1. Cadastrar Turma");
        System.out.println("2. Listar Todas as Turmas");
        System.out.println("3. Buscar Turma");
        System.out.println("4. Atribuir Professor");
        System.out.println("5. Excluir Turma");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: cadastrarTurma(); break;
            case 2: listarTodasTurmas(); break;
            case 3: buscarTurma(); break;
            case 4: atribuirProfessorTurma(); break;
            case 5: excluirTurma(); break;
        }
    }
    
    private static void cadastrarTurma() {
        System.out.println("\n📝 CADASTRAR TURMA");
        
        System.out.print("Número da Turma: ");
        String codigo = scanner.nextLine();
        System.out.print("Ano: ");
        int ano = lerInt();
        System.out.print("Vagas: ");
        int vagas = lerInt();
        
        Turma turma = AcademicoFactory.criarTurma(codigo, ano, vagas);
        
        turmaDAO.inserir(turma);
        System.out.println("Turma cadastrada com sucesso! ID: " + turma.getId());
    }
    
    private static void listarTodasTurmas() {
        System.out.println("\n🏛️  LISTA DE TURMAS");
        List<Turma> turmas = turmaDAO.buscarTodos();
        
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-15s %-10s %-10s%n",
                            "ID", "Número Turma", "Ano", "Vagas");
            System.out.println("═".repeat(100));
            
            for (Turma turma : turmas) {
                System.out.printf("%-5d %-15s %-10d %-10d%n",
                                turma.getId(),
                                turma.getNumeroTurma(),
                                turma.getAno(),
                                turma.getVagas());
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void buscarTurma() {
        System.out.print("\nDigite o ID da turma: ");
        Long id = lerLong();
        
        Turma turma = turmaDAO.buscarPorId(id);
        if (turma != null) {
            System.out.println("\n═══ DETALHES DA TURMA ═══");
            System.out.println("ID: " + turma.getId());
            System.out.println("Número Turma: " + turma.getNumeroTurma());
            System.out.println("Ano: " + turma.getAno());
            System.out.println("Vagas: " + turma.getVagas());
        } else {
            System.out.println("Turma não encontrada!");
        }
    }
    
    private static void atribuirProfessorTurma() {
        System.out.println("\n👨‍🏫 ATRIBUIR PROFESSOR À TURMA");
        System.out.print("ID da Turma: ");
        Long idTurma = lerLong();
        
        Turma turma = turmaDAO.buscarPorId(idTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada!");
            return;
        }
        
        listarTodosProfessores();
        
        System.out.print("\nID do Professor: ");
        Long idProfessor = lerLong();
        
        Professor professor = professorDAO.buscarPorId(idProfessor);
        if (professor == null) {
            System.out.println("Professor não encontrado!");
            return;
        }
        
        turma.setProfessor(professor);
        turmaDAO.atualizar(turma);
        System.out.println("Professor atribuído à turma com sucesso!");
    }
    
    private static void excluirTurma() {
        System.out.print("\nDigite o ID da turma a excluir: ");
        Long id = lerLong();
        
        Turma turma = turmaDAO.buscarPorId(id);
        if (turma == null) {
            System.out.println("Turma não encontrada!");
            return;
        }
        
        System.out.print("Confirma a exclusão da turma " + turma.getNumeroTurma() + "? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            turmaDAO.deletar(turma);
            System.out.println("Turma excluída com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - GERENCIAR MENSALIDADES
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuGerenciarMensalidades() {
        System.out.println("\n═══ GERENCIAR MENSALIDADES ═══");
        System.out.println("1. Criar Mensalidade");
        System.out.println("2. Listar Todas as Mensalidades");
        System.out.println("3. Registrar Pagamento");
        System.out.println("4. Aplicar Desconto");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: criarMensalidade(); break;
            case 2: listarTodasMensalidades(); break;
            case 3: registrarPagamento(); break;
            case 4: aplicarDesconto(); break;
        }
    }
    
    private static void criarMensalidade() {
        System.out.println("\n📝 CRIAR MENSALIDADE");
        
        listarTodosAlunos();
        
        System.out.print("\nID do Aluno: ");
        Long idAluno = lerLong();
        
        Aluno aluno = alunoDAO.buscarPorId(idAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        
        System.out.print("Valor: R$ ");
        double valor = lerDouble();
        System.out.print("Data de Vencimento (dd/mm/aaaa): ");
        String dataVencimento = scanner.nextLine();
        
        Mensalidade mensalidade = AcademicoFactory.criarMensalidade(valor, "0", dataVencimento, aluno);
        
        mensalidadeDAO.inserir(mensalidade);
        System.out.println("Mensalidade criada com sucesso! ID: " + mensalidade.getId());
    }
    
    private static void listarTodasMensalidades() {
        System.out.println("\n💰 LISTA DE MENSALIDADES");
        List<Mensalidade> mensalidades = mensalidadeDAO.buscarTodos();
        
        if (mensalidades.isEmpty()) {
            System.out.println("Nenhuma mensalidade cadastrada.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-30s %-15s %-15s %-10s%n",
                            "ID", "Aluno", "Valor", "Vencimento", "Desconto");
            System.out.println("═".repeat(100));
            
            for (Mensalidade mens : mensalidades) {
                System.out.printf("%-5d %-30s R$ %-12.2f %-15s %-10s%n",
                                mens.getId(),
                                mens.getAluno() != null ? mens.getAluno().getNome() : "N/A",
                                mens.getValor(),
                                mens.getDataVencimento(),
                                mens.getDesconto() + "%");
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void registrarPagamento() {
        System.out.println("\n💳 REGISTRAR PAGAMENTO");
        System.out.print("ID da Mensalidade: ");
        Long id = lerLong();
        
        Mensalidade mens = mensalidadeDAO.buscarPorId(id);
        if (mens == null) {
            System.out.println("Mensalidade não encontrada!");
            return;
        }
        
        System.out.println("Valor a pagar: R$ " + mens.getValor());
        System.out.print("Confirmar pagamento? (S/N): ");
        String confirma = scanner.nextLine();
        
        if (confirma.equalsIgnoreCase("S")) {
            // Aqui você pode adicionar lógica de registro de pagamento
            System.out.println("Pagamento registrado com sucesso!");
        } else {
            System.out.println("Pagamento cancelado.");
        }
    }
    
    private static void aplicarDesconto() {
        System.out.println("\n💸 APLICAR DESCONTO");
        System.out.print("ID da Mensalidade: ");
        Long id = lerLong();
        
        Mensalidade mens = mensalidadeDAO.buscarPorId(id);
        if (mens == null) {
            System.out.println("Mensalidade não encontrada!");
            return;
        }
        
        System.out.print("Desconto (%): ");
        String desconto = scanner.nextLine();
        
        mens.setDesconto(desconto);
        mensalidadeDAO.atualizar(mens);
        System.out.println("Desconto aplicado com sucesso!");
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES ADMINISTRATIVAS - RELATÓRIOS
    // ═══════════════════════════════════════════════════════════════
    
    private static void menuRelatoriosGerais() {
        System.out.println("\n═══ RELATÓRIOS GERAIS ═══");
        System.out.println("1. Relatório de Alunos");
        System.out.println("2. Relatório de Professores");
        System.out.println("3. Relatório de Turmas");
        System.out.println("4. Relatório de Mensalidades");
        System.out.println("0. Voltar");
        System.out.print("\n➤ Escolha uma opção: ");
        
        int opcao = lerOpcao();
        
        switch (opcao) {
            case 1: listarTodosAlunos(); break;
            case 2: listarTodosProfessores(); break;
            case 3: listarTodasTurmas(); break;
            case 4: listarTodasMensalidades(); break;
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES DO PROFESSOR
    // ═══════════════════════════════════════════════════════════════
    
    private static void visualizarMinhasTurmasProfessor() {
        Professor prof = (Professor) usuarioLogado;
        System.out.println("\n📚 MINHAS TURMAS");
        
        List<Turma> turmas = turmaDAO.buscarTodos();
        List<Turma> minhasTurmas = turmas.stream()
            .filter(t -> t.getProfessor() != null && t.getProfessor().getId().equals(prof.getId()))
            .toList();
        
        if (minhasTurmas.isEmpty()) {
            System.out.println("Você não está atribuído a nenhuma turma.");
        } else {
            System.out.println("═".repeat(100));
            System.out.printf("%-5s %-15s %-10s %-10s%n",
                            "ID", "Número Turma", "Ano", "Vagas");
            System.out.println("═".repeat(100));
            
            for (Turma turma : minhasTurmas) {
                System.out.printf("%-5d %-15s %-10d %-10d%n",
                                turma.getId(),
                                turma.getNumeroTurma(),
                                turma.getAno(),
                                turma.getVagas());
            }
            System.out.println("═".repeat(100));
        }
    }
    
    private static void visualizarAlunosDasTurmas() {
        System.out.println("\n👥 ALUNOS DAS MINHAS TURMAS");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    private static void lancarNotasProfessor() {
        System.out.println("\n📝 LANÇAR NOTAS");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    private static void criarAvaliacaoProfessor() {
        System.out.println("\n📊 CRIAR AVALIAÇÃO");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    private static void consultarBoletinsProfessor() {
        System.out.println("\n📋 CONSULTAR BOLETINS");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES DO ALUNO
    // ═══════════════════════════════════════════════════════════════
    
    private static void visualizarMinhasDisciplinas() {
        Aluno aluno = (Aluno) usuarioLogado;
        System.out.println("\n📚 MINHAS DISCIPLINAS");
        System.out.println("Disciplinas matriculadas: " + aluno.getDisciplinasMatriculadas());
    }
    
    private static void visualizarMeuBoletim() {
        System.out.println("\n📋 MEU BOLETIM");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    private static void visualizarMinhasMensalidades() {
        Aluno aluno = (Aluno) usuarioLogado;
        System.out.println("\n💰 MINHAS MENSALIDADES");
        
        List<Mensalidade> mensalidades = mensalidadeDAO.buscarTodos();
        List<Mensalidade> minhasMensalidades = mensalidades.stream()
            .filter(m -> m.getAluno() != null && m.getAluno().getId().equals(aluno.getId()))
            .toList();
        
        if (minhasMensalidades.isEmpty()) {
            System.out.println("Nenhuma mensalidade encontrada.");
        } else {
            System.out.println("═".repeat(80));
            System.out.printf("%-5s %-15s %-15s %-10s%n", "ID", "Valor", "Vencimento", "Desconto");
            System.out.println("═".repeat(80));
            
            for (Mensalidade mens : minhasMensalidades) {
                System.out.printf("%-5d R$ %-12.2f %-15s %-10s%n",
                                mens.getId(),
                                mens.getValor(),
                                mens.getDataVencimento(),
                                mens.getDesconto() + "%");
            }
            System.out.println("═".repeat(80));
        }
    }
    
    private static void realizarMatriculaEmDisciplina() {
        System.out.println("\n📝 MATRÍCULA EM DISCIPLINA");
        
        listarTodasDisciplinas();
        
        System.out.print("\nDigite o ID da disciplina para se matricular: ");
        Long idDisciplina = lerLong();
        
        Disciplina disc = disciplinaDAO.buscarPorId(idDisciplina);
        if (disc != null) {
            Aluno aluno = (Aluno) usuarioLogado;
            aluno.getDisciplinasMatriculadas().add(disc.getNome());
            alunoDAO.atualizar(aluno);
            System.out.println("Matrícula realizada com sucesso!");
        } else {
            System.out.println("Disciplina não encontrada!");
        }
    }
    
    private static void realizarInscricaoExame() {
        System.out.println("\n📜 INSCRIÇÃO EM EXAME");
        System.out.println("Funcionalidade em desenvolvimento...");
    }
    
    // ═══════════════════════════════════════════════════════════════
    // FUNÇÕES COMUNS
    // ═══════════════════════════════════════════════════════════════
    
    private static void visualizarMeusDados() {
        System.out.println("\n👤 MEUS DADOS");
        
        if (usuarioLogado instanceof Aluno) {
            exibirDetalhesAluno((Aluno) usuarioLogado);
        } else if (usuarioLogado instanceof Professor) {
            Professor prof = (Professor) usuarioLogado;
            System.out.println("ID: " + prof.getId());
            System.out.println("Nome: " + prof.getNome());
            System.out.println("CPF: " + prof.getCpf());
            System.out.println("ID Professor: " + prof.getIdProfessor());
            System.out.println("Formação: " + prof.getFormacao());
            System.out.println("Disciplina: " + prof.getDisciplinaLecionada());
        } else if (usuarioLogado instanceof Funcionario) {
            Funcionario func = (Funcionario) usuarioLogado;
            System.out.println("ID: " + func.getId());
            System.out.println("Nome: " + func.getNome());
            System.out.println("CPF: " + func.getCpf());
            System.out.println("Cargo: " + func.getCargo());
            System.out.println("Usuário: " + func.getUsuario());
        }
    }
    
    // ═══════════════════════════════════════════════════════════════
    // UTILITÁRIOS
    // ═══════════════════════════════════════════════════════════════
    
    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static int lerInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    private static Long lerLong() {
        try {
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
    
    private static double lerDouble() {
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
