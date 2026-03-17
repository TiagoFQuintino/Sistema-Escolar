package menu;

import excecao.ExcecaoEmprestimo;
import excecao.ExcecaoPessoa;
import excecao.ExcecaoRecurso;
import excecao.ExcecaoReserva;
import fachada.SistemaFachada;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import modelo.*;

/**
 * Classe principal que representa a interface de console do sistema escolar.
 * Responsavel por exibir menus, ler entradas do usuario e acionar a fachada.
 * Obtem a instancia unica da fachada via Singleton.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Main {

    private static final SistemaFachada sistema = SistemaFachada.getInstancia();
    private static final Scanner leitor = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:  menuCadastrarAluno();          break;
                case 2:  menuCadastrarProfessor();      break;
                case 3:  menuCadastrarEquipamento();    break;
                case 4:  menuCadastrarSala();           break;
                case 5:  menuRealizarEmprestimo();      break;
                case 6:  menuRegistrarDevolucao();      break;
                case 7:  menuReservarSala();            break;
                case 8:  menuCancelarReserva();         break;
                case 9:  menuListarPessoas();           break;
                case 10: menuBuscarPessoa();            break;
                case 11: menuListarEquipamentos();      break;
                case 12: menuListarSalas();             break;
                case 13: menuTransacoesAtivas();        break;
                case 14: menuListarEmprestimosAtivos(); break;
                case 15: menuListarReservasAtivas();    break;
                case 16: menuListarTodosEmprestimos();  break;
                case 17: menuListarTodasReservas();     break;
                case 18: menuResolverPendencia();       break;
                case 19: menuBloquearPessoa();          break;
                case 20: menuRemoverEquipamento();      break;
                case 21: menuRemoverSala();             break;
                case 22: menuRemoverPessoa();           break;
                case 0:
                    System.out.println("\nSaindo do sistema. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida! Tente novamente.");
            }

            if (opcao != 0) {
                System.out.println("\nPressione ENTER para continuar...");
                leitor.nextLine();
            }

        } while (opcao != 0);

        leitor.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n========== SISTEMA ESCOLAR ==========");
        System.out.println(" --- CADASTROS ---");
        System.out.println("  1 - Cadastrar Aluno");
        System.out.println("  2 - Cadastrar Professor");
        System.out.println("  3 - Cadastrar Equipamento");
        System.out.println("  4 - Cadastrar Sala");
        System.out.println(" --- EMPRESTIMOS ---");
        System.out.println("  5 - Realizar Emprestimo");
        System.out.println("  6 - Registrar Devolucao");
        System.out.println(" --- RESERVAS ---");
        System.out.println("  7 - Reservar Sala");
        System.out.println("  8 - Cancelar Reserva");
        System.out.println(" --- CONSULTAS ---");
        System.out.println("  9 - Listar Pessoas");
        System.out.println(" 10 - Buscar Pessoa por Matricula");
        System.out.println(" 11 - Listar Equipamentos");
        System.out.println(" 12 - Listar Salas");
        System.out.println(" 13 - Ver Todas as Transacoes Ativas");
        System.out.println(" 14 - Listar Emprestimos Ativos");
        System.out.println(" 15 - Listar Reservas Ativas");
        System.out.println(" 16 - Historico de Emprestimos");
        System.out.println(" 17 - Historico de Reservas");
        System.out.println(" --- PENDENCIAS E REMOCOES ---");
        System.out.println(" 18 - Resolver Pendencia de Pessoa");
        System.out.println(" 19 - Bloquear Pessoa Manualmente");
        System.out.println(" 20 - Remover Equipamento");
        System.out.println(" 21 - Remover Sala");
        System.out.println(" 22 - Remover Pessoa");
        System.out.println("  0 - Sair");
        System.out.println("=====================================");
    }

    // ========================= CADASTROS =========================

    private static void menuCadastrarAluno() {
        System.out.println("\n--- CADASTRAR ALUNO ---");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("Matricula: ");
        String matricula = leitor.nextLine();
        System.out.print("Email: ");
        String email = leitor.nextLine();
        System.out.print("Curso: ");
        String curso = leitor.nextLine();

        try {
            sistema.cadastrarAluno(nome, matricula, email, curso);
            System.out.println("Aluno cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO DE ENTRADA: " + e.getMessage());
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO AO CADASTRAR ALUNO: " + e.getMessage());
        }
    }

    private static void menuCadastrarProfessor() {
        System.out.println("\n--- CADASTRAR PROFESSOR ---");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("Matricula: ");
        String matricula = leitor.nextLine();
        System.out.print("Email: ");
        String email = leitor.nextLine();
        System.out.print("Departamento: ");
        String departamento = leitor.nextLine();

        try {
            sistema.cadastrarProfessor(nome, matricula, email, departamento);
            System.out.println("Professor cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO DE ENTRADA: " + e.getMessage());
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO AO CADASTRAR PROFESSOR: " + e.getMessage());
        }
    }

    private static void menuCadastrarEquipamento() {
        System.out.println("\n--- CADASTRAR EQUIPAMENTO ---");
        System.out.print("Codigo: ");
        String codigo = leitor.nextLine();
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        System.out.print("Descricao: ");
        String descricao = leitor.nextLine();

        try {
            sistema.cadastrarEquipamento(codigo, nome, descricao);
            System.out.println("Equipamento cadastrado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO DE ENTRADA: " + e.getMessage());
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO AO CADASTRAR EQUIPAMENTO: " + e.getMessage());
        }
    }

    private static void menuCadastrarSala() {
        System.out.println("\n--- CADASTRAR SALA ---");
        System.out.print("Codigo: ");
        String codigo = leitor.nextLine();
        System.out.print("Nome: ");
        String nome = leitor.nextLine();
        int capacidade = lerInteiro("Capacidade: ");

        try {
            sistema.cadastrarSala(codigo, nome, capacidade);
            System.out.println("Sala cadastrada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO DE ENTRADA: " + e.getMessage());
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO AO CADASTRAR SALA: " + e.getMessage());
        }
    }

    // ========================= EMPRESTIMOS =========================

    private static void menuRealizarEmprestimo() {
        System.out.println("\n--- REALIZAR EMPRESTIMO ---");

        List<Equipamento> disponiveis = sistema.listarEquipamentosDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum equipamento disponivel no momento.");
            return;
        }

        System.out.println("\nEquipamentos disponiveis:");
        for (Equipamento e : disponiveis) {
            System.out.println("  " + e);
        }

        System.out.print("\nMatricula da pessoa: ");
        String matricula = leitor.nextLine();
        System.out.print("Codigo do equipamento: ");
        String codigo = leitor.nextLine();

        try {
            sistema.realizarEmprestimo(matricula, codigo);
            System.out.println("Emprestimo realizado com sucesso! ID: #" + sistema.getIdUltimoEmprestimo());
        } catch (ExcecaoEmprestimo e) {
            System.out.println("ERRO NO EMPRESTIMO: " + e.getMessage());
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO NA PESSOA: " + e.getMessage());
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO NO RECURSO: " + e.getMessage());
        }
    }

    private static void menuRegistrarDevolucao() {
        System.out.println("\n--- REGISTRAR DEVOLUCAO ---");

        List<Emprestimo> ativos = sistema.listarEmprestimosAtivos();
        if (ativos.isEmpty()) {
            System.out.println("Nenhum emprestimo ativo no momento.");
            return;
        }

        System.out.println("\nEmprestimos ativos:");
        for (Emprestimo e : ativos) {
            System.out.println("  " + e);
        }

        int id = lerInteiro("\nID do emprestimo: ");

        System.out.print("Houve algum problema com o equipamento? (S/N): ");
        String resposta = leitor.nextLine();
        String problema = null;

        if (resposta.equalsIgnoreCase("S")) {
            System.out.print("Descreva o problema: ");
            problema = leitor.nextLine();
        }

        try {
            sistema.registrarDevolucao(id, problema);
            System.out.println("Devolucao registrada com sucesso!");
            if (problema != null && !problema.trim().isEmpty()) {
                System.out.println("Problema registrado. Pessoa bloqueada ate resolucao da pendencia.");
            }
        } catch (ExcecaoEmprestimo e) {
            System.out.println("ERRO NA DEVOLUCAO: " + e.getMessage());
        }
    }

    // ========================= RESERVAS =========================

    private static void menuReservarSala() {
        System.out.println("\n--- RESERVAR SALA ---");

        List<Sala> disponiveis = sistema.listarSalasDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhuma sala disponivel no momento.");
            return;
        }

        System.out.println("\nSalas disponiveis:");
        for (Sala s : disponiveis) {
            System.out.println("  " + s);
        }

        System.out.print("\nMatricula da pessoa: ");
        String matricula = leitor.nextLine();
        System.out.print("Codigo da sala: ");
        String codigo = leitor.nextLine();

        try {
            sistema.reservarSala(matricula, codigo);
            System.out.println("Sala reservada com sucesso! ID da reserva: #" + sistema.getIdUltimaReserva());
        } catch (ExcecaoReserva e) {
            System.out.println("ERRO NA RESERVA: " + e.getMessage());
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO NA PESSOA: " + e.getMessage());
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO NO RECURSO: " + e.getMessage());
        }
    }

    private static void menuCancelarReserva() {
        System.out.println("\n--- CANCELAR RESERVA ---");

        List<ReservaSala> ativas = sistema.listarReservasAtivas();
        if (ativas.isEmpty()) {
            System.out.println("Nenhuma reserva ativa no momento.");
            return;
        }

        System.out.println("\nReservas ativas:");
        for (ReservaSala r : ativas) {
            System.out.println("  " + r);
        }

        int id = lerInteiro("\nID da reserva a cancelar: ");

        try {
            sistema.cancelarReserva(id);
            System.out.println("Reserva #" + id + " cancelada e removida com sucesso!");
        } catch (ExcecaoReserva e) {
            System.out.println("ERRO AO CANCELAR RESERVA: " + e.getMessage());
        }
    }

    // ========================= CONSULTAS =========================

    private static void menuListarPessoas() {
        System.out.println("\n--- LISTA DE PESSOAS ---");
        List<Pessoa> pessoas = sistema.listarPessoas();

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }

        // Polimorfismo: descreverPessoa() chama getTipo() e getLimiteEmprestimos()
        // via referencia Pessoa; o codigo executado depende do tipo real do objeto.
        for (Pessoa p : pessoas) {
            System.out.println("  " + sistema.descreverPessoa(p));
        }
    }

    private static void menuBuscarPessoa() {
        System.out.println("\n--- BUSCAR PESSOA POR MATRICULA ---");
        System.out.print("Matricula: ");
        String matricula = leitor.nextLine();

        try {
            Pessoa p = sistema.buscarPessoa(matricula);
            System.out.println("\nPessoa encontrada:");
            System.out.println("  " + sistema.descreverPessoa(p));
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }

    private static void menuListarEquipamentos() {
        System.out.println("\n--- LISTA DE EQUIPAMENTOS ---");

        List<Equipamento> disponiveis = sistema.listarEquipamentosDisponiveis();
        List<Equipamento> emprestados = sistema.listarEquipamentosEmprestados();

        System.out.println("\nDISPONIVEIS (" + disponiveis.size() + "):");
        if (disponiveis.isEmpty()) {
            System.out.println("  Nenhum equipamento disponivel.");
        } else {
            for (Equipamento e : disponiveis) {
                System.out.println("  " + e);
            }
        }

        System.out.println("\nEMPRESTADOS (" + emprestados.size() + "):");
        if (emprestados.isEmpty()) {
            System.out.println("  Nenhum equipamento emprestado.");
        } else {
            for (Equipamento e : emprestados) {
                System.out.println("  " + e);
            }
        }
    }

    private static void menuListarSalas() {
        System.out.println("\n--- LISTA DE SALAS ---");
        List<Sala> salas = sistema.listarSalas();

        if (salas.isEmpty()) {
            System.out.println("Nenhuma sala cadastrada.");
            return;
        }

        for (Sala s : salas) {
            System.out.println("  " + s);
        }
    }

    /**
     * Exibe todas as transacoes ativas (emprestimos e reservas) usando a interface
     * Transacao polimorficamente atraves da fachada.
     */
    private static void menuTransacoesAtivas() {
        System.out.println("\n--- TRANSACOES ATIVAS ---");
        sistema.imprimirTransacoesAtivas();
    }

    private static void menuListarEmprestimosAtivos() {
        System.out.println("\n--- EMPRESTIMOS ATIVOS ---");
        List<Emprestimo> ativos = sistema.listarEmprestimosAtivos();

        if (ativos.isEmpty()) {
            System.out.println("Nenhum emprestimo ativo no momento.");
            return;
        }

        for (Emprestimo e : ativos) {
            System.out.println("  " + e);
        }
    }

    private static void menuListarReservasAtivas() {
        System.out.println("\n--- RESERVAS ATIVAS ---");
        List<ReservaSala> ativas = sistema.listarReservasAtivas();

        if (ativas.isEmpty()) {
            System.out.println("Nenhuma reserva ativa no momento.");
            return;
        }

        for (ReservaSala r : ativas) {
            System.out.println("  " + r);
        }
    }

    private static void menuListarTodosEmprestimos() {
        System.out.println("\n--- HISTORICO COMPLETO DE EMPRESTIMOS ---");
        List<Emprestimo> todos = sistema.listarTodosEmprestimos();

        if (todos.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado.");
            return;
        }

        for (Emprestimo e : todos) {
            System.out.println("  " + e);
        }
    }

    private static void menuListarTodasReservas() {
        System.out.println("\n--- HISTORICO COMPLETO DE RESERVAS ---");
        List<ReservaSala> todas = sistema.listarTodasReservas();

        if (todas.isEmpty()) {
            System.out.println("Nenhuma reserva registrada.");
            return;
        }

        for (ReservaSala r : todas) {
            System.out.println("  " + r);
        }
    }

    // ========================= PENDENCIAS E REMOCOES =========================

    private static void menuResolverPendencia() {
        System.out.println("\n--- RESOLVER PENDENCIA ---");
        menuListarPessoas();

        System.out.print("\nMatricula da pessoa: ");
        String matricula = leitor.nextLine();

        try {
            boolean resolveu = sistema.resolverPendencia(matricula);
            if (resolveu) {
                System.out.println("Pendencia resolvida. Pessoa desbloqueada com sucesso.");
            } else {
                System.out.println("Esta pessoa nao possui pendencias registradas.");
            }
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }

    private static void menuBloquearPessoa() {
        System.out.println("\n--- BLOQUEAR PESSOA MANUALMENTE ---");
        menuListarPessoas();

        System.out.print("\nMatricula da pessoa a bloquear: ");
        String matricula = leitor.nextLine();

        try {
            sistema.bloquearPessoa(matricula);
            System.out.println("Pessoa bloqueada. Para desbloquear, use a opcao 'Resolver Pendencia'.");
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }

    private static void menuRemoverEquipamento() {
        System.out.println("\n--- REMOVER EQUIPAMENTO ---");

        List<Equipamento> disponiveis = sistema.listarEquipamentosDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum equipamento disponivel para remocao.");
            return;
        }

        System.out.println("\nEquipamentos disponiveis (apenas estes podem ser removidos):");
        for (Equipamento e : disponiveis) {
            System.out.println("  " + e);
        }

        System.out.print("\nCodigo do equipamento a remover: ");
        String codigo = leitor.nextLine();

        try {
            sistema.removerEquipamento(codigo);
            System.out.println("Equipamento removido com sucesso.");
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO AO REMOVER: " + e.getMessage());
        }
    }

    private static void menuRemoverSala() {
        System.out.println("\n--- REMOVER SALA ---");

        List<Sala> disponiveis = sistema.listarSalasDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhuma sala disponivel para remocao.");
            return;
        }

        System.out.println("\nSalas disponiveis (apenas estas podem ser removidas):");
        for (Sala s : disponiveis) {
            System.out.println("  " + s);
        }

        System.out.print("\nCodigo da sala a remover: ");
        String codigo = leitor.nextLine();

        try {
            sistema.removerSala(codigo);
            System.out.println("Sala removida com sucesso.");
        } catch (ExcecaoRecurso e) {
            System.out.println("ERRO AO REMOVER: " + e.getMessage());
        }
    }

    private static void menuRemoverPessoa() {
        System.out.println("\n--- REMOVER PESSOA ---");
        menuListarPessoas();

        System.out.print("\nMatricula da pessoa a remover: ");
        String matricula = leitor.nextLine();

        try {
            sistema.removerPessoa(matricula);
            System.out.println("Pessoa removida com sucesso.");
        } catch (ExcecaoPessoa e) {
            System.out.println("ERRO AO REMOVER: " + e.getMessage());
        }
    }

    // ========================= AUXILIARES =========================

    /**
     * Le um numero inteiro do console, tratando entradas invalidas com
     * InputMismatchException da biblioteca padrao do Java.
     */
    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int numero = leitor.nextInt();
                leitor.nextLine();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida! Digite apenas numeros inteiros.");
                leitor.nextLine();
            }
        }
    }
}
