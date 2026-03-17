package fachada;

import excecao.ExcecaoEmprestimo;
import excecao.ExcecaoPessoa;
import excecao.ExcecaoRecurso;
import excecao.ExcecaoReserva;
import modelo.*;
import repositorio.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Fachada do sistema escolar. Centraliza todas as operacoes e coordena
 * as interacoes entre os repositorios e as classes de modelo.
 * E o unico ponto de acesso da camada de menu a logica de negocio.
 * Implementada como Singleton para garantir que haja apenas uma instancia
 * do sistema em execucao.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class SistemaFachada {

    private static SistemaFachada instancia;

    // Repositorios declarados pelas interfaces especificas, sem necessidade de cast.
    // A fachada depende das abstracoes, nao das implementacoes concretas.
    private final RepositorioDePessoas      repPessoas;
    private final RepositorioDeEquipamentos repEquipamentos;
    private final RepositorioDeSalas        repSalas;
    private final RepositorioEmprestimos    repEmprestimos;
    private final RepositorioReservas       repReservas;

    private SistemaFachada() {
        this.repPessoas      = new RepositorioPessoas();
        this.repEquipamentos = new RepositorioEquipamentos();
        this.repSalas        = new RepositorioSalas();
        this.repEmprestimos  = new RepositorioEmprestimos();
        this.repReservas     = new RepositorioReservas();
        carregarDadosIniciais();
    }

    /**
     * Retorna a unica instancia da fachada (padrao Singleton).
     * Garante que toda a aplicacao compartilhe o mesmo estado do sistema.
     */
    public static SistemaFachada getInstancia() {
        if (instancia == null) {
            instancia = new SistemaFachada();
        }
        return instancia;
    }

    /**
     * Popula o sistema com dados iniciais para facilitar os testes e demonstracao.
     */
    private void carregarDadosIniciais() {
        repPessoas.adicionar(new Aluno("Joao Silva",    "2021001", "joao@email.com",   "Ciencia da Computacao"));
        repPessoas.adicionar(new Aluno("Maria Santos",  "2021002", "maria@email.com",  "Engenharia Eletrica"));
        repPessoas.adicionar(new Professor("Carlos Mendes", "P001", "carlos@email.com", "Computacao"));
        repPessoas.adicionar(new Professor("Ana Lima",      "P002", "ana@email.com",    "Matematica"));

        repEquipamentos.adicionar(new Equipamento("E001", "Notebook Dell",    "Core i5, 8GB RAM"));
        repEquipamentos.adicionar(new Equipamento("E002", "Projetor Epson",   "3000 lumens, HDMI"));
        repEquipamentos.adicionar(new Equipamento("E003", "Camera Canon",     "24MP, lente 18-55mm"));
        repEquipamentos.adicionar(new Equipamento("E004", "Tablet Samsung",   "10 polegadas, Android"));

        repSalas.adicionar(new Sala("S001", "Laboratorio de Informatica 1", 20));
        repSalas.adicionar(new Sala("S002", "Sala de Reunioes",             10));
        repSalas.adicionar(new Sala("S003", "Auditorio Principal",          50));
    }

    // ========================= PESSOAS =========================

    /**
     * Cadastra um novo aluno no sistema.
     * Lanca ExcecaoPessoa se a matricula ja existir ou campos estiverem vazios.
     * Lanca IllegalArgumentException se nome ou matricula forem nulos.
     */
    public void cadastrarAluno(String nome, String matricula, String email, String curso)
            throws ExcecaoPessoa {
        validarCamposObrigatorios(nome, matricula);
        if (repPessoas.existeMatricula(matricula)) {
            throw new ExcecaoPessoa("Ja existe uma pessoa cadastrada com a matricula '" + matricula + "'.");
        }
        repPessoas.adicionar(new Aluno(nome, matricula, email, curso));
    }

    /**
     * Cadastra um novo professor no sistema.
     * Lanca ExcecaoPessoa se a matricula ja existir ou campos estiverem vazios.
     * Lanca IllegalArgumentException se nome ou matricula forem nulos.
     */
    public void cadastrarProfessor(String nome, String matricula, String email, String departamento)
            throws ExcecaoPessoa {
        validarCamposObrigatorios(nome, matricula);
        if (repPessoas.existeMatricula(matricula)) {
            throw new ExcecaoPessoa("Ja existe uma pessoa cadastrada com a matricula '" + matricula + "'.");
        }
        repPessoas.adicionar(new Professor(nome, matricula, email, departamento));
    }

    public Pessoa buscarPessoa(String matricula) throws ExcecaoPessoa {
        return repPessoas.buscarPorMatricula(matricula);
    }

    public List<Pessoa> listarPessoas() {
        return repPessoas.listarTodos();
    }

    /**
     * Remove uma pessoa do sistema pela matricula.
     * Lanca ExcecaoPessoa se a pessoa nao for encontrada ou possuir emprestimos ativos.
     */
    public void removerPessoa(String matricula) throws ExcecaoPessoa {
        Pessoa pessoa = repPessoas.buscarPorMatricula(matricula);
        if (repEmprestimos.contarEmprestimosAtivos(matricula) > 0) {
            throw new ExcecaoPessoa("Nao e possivel remover: " + pessoa.getNome()
                    + " possui emprestimos ativos.");
        }
        repPessoas.remover(pessoa);
    }

    /**
     * Bloqueia uma pessoa impedindo-a de fazer novos emprestimos e reservas.
     * Registra tambem a pendencia, pois bloqueio manual pressupoe irregularidade.
     */
    public void bloquearPessoa(String matricula) throws ExcecaoPessoa {
        Pessoa p = repPessoas.buscarPorMatricula(matricula);
        p.setBloqueado(true);
        p.setTemPendencia(true);
    }

    /**
     * Resolve a pendencia de uma pessoa, liberando-a para novas operacoes.
     * Retorna false se a pessoa nao tiver pendencia registrada.
     */
    public boolean resolverPendencia(String matricula) throws ExcecaoPessoa {
        Pessoa p = repPessoas.buscarPorMatricula(matricula);
        if (!p.isTemPendencia()) {
            return false;
        }
        p.setTemPendencia(false);
        p.setBloqueado(false);
        return true;
    }

    /**
     * Retorna uma descricao textual formatada de uma pessoa.
     * O metodo getTipo() e getLimiteEmprestimos() sao chamados via referencia
     * abstrata Pessoa, demonstrando polimorfismo: o codigo executado depende
     * do tipo real do objeto (Aluno ou Professor) em tempo de execucao.
     */
    public String descreverPessoa(Pessoa p) {
        return p + " | Limite de emprestimos: " + p.getLimiteEmprestimos();
    }

    // ========================= EQUIPAMENTOS =========================

    /**
     * Cadastra um novo equipamento no sistema.
     * Lanca ExcecaoRecurso se o codigo ja estiver em uso.
     * Lanca IllegalArgumentException se o codigo for nulo ou vazio.
     */
    public void cadastrarEquipamento(String codigo, String nome, String descricao)
            throws ExcecaoRecurso {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O codigo do equipamento nao pode ser vazio.");
        }
        if (repEquipamentos.existeCodigo(codigo)) {
            throw new ExcecaoRecurso("Ja existe um equipamento com o codigo '" + codigo + "'.");
        }
        repEquipamentos.adicionar(new Equipamento(codigo, nome, descricao));
    }

    /**
     * Remove um equipamento do sistema pelo codigo.
     * Lanca ExcecaoRecurso se o equipamento nao for encontrado ou estiver emprestado.
     */
    public void removerEquipamento(String codigo) throws ExcecaoRecurso {
        Equipamento eq = repEquipamentos.buscarPorCodigo(codigo);
        if (!eq.isDisponivel()) {
            throw new ExcecaoRecurso("Nao e possivel remover: o equipamento '"
                    + eq.getNome() + "' esta atualmente emprestado.");
        }
        repEquipamentos.remover(eq);
    }

    public List<Equipamento> listarEquipamentos() {
        return repEquipamentos.listarTodos();
    }

    public List<Equipamento> listarEquipamentosDisponiveis() {
        return repEquipamentos.listarDisponiveis();
    }

    public List<Equipamento> listarEquipamentosEmprestados() {
        return repEquipamentos.listarEmprestados();
    }

    // ========================= SALAS =========================

    /**
     * Cadastra uma nova sala no sistema.
     * Lanca ExcecaoRecurso se o codigo ja estiver em uso.
     * Lanca IllegalArgumentException se codigo for vazio ou capacidade invalida.
     */
    public void cadastrarSala(String codigo, String nome, int capacidade)
            throws ExcecaoRecurso {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O codigo da sala nao pode ser vazio.");
        }
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade da sala deve ser maior que zero.");
        }
        if (repSalas.existeCodigo(codigo)) {
            throw new ExcecaoRecurso("Ja existe uma sala com o codigo '" + codigo + "'.");
        }
        repSalas.adicionar(new Sala(codigo, nome, capacidade));
    }

    /**
     * Remove uma sala do sistema pelo codigo.
     * Lanca ExcecaoRecurso se a sala nao for encontrada ou estiver reservada.
     */
    public void removerSala(String codigo) throws ExcecaoRecurso {
        Sala sala = repSalas.buscarPorCodigo(codigo);
        if (!sala.isDisponivel()) {
            throw new ExcecaoRecurso("Nao e possivel remover: a sala '"
                    + sala.getNome() + "' possui reserva ativa.");
        }
        repSalas.remover(sala);
    }

    public List<Sala> listarSalas() {
        return repSalas.listarTodos();
    }

    public List<Sala> listarSalasDisponiveis() {
        return repSalas.listarDisponiveis();
    }

    // ========================= EMPRESTIMOS =========================

    /**
     * Realiza o emprestimo de um equipamento para uma pessoa.
     * Usa polimorfismo para verificar o limite de emprestimos conforme o tipo da pessoa:
     * alunos tem limite 1, professores tem limite 3.
     * Lanca ExcecaoEmprestimo, ExcecaoPessoa ou ExcecaoRecurso conforme o problema.
     */
    public void realizarEmprestimo(String matricula, String codigoEquipamento)
            throws ExcecaoEmprestimo, ExcecaoPessoa, ExcecaoRecurso {

        Pessoa pessoa = repPessoas.buscarPorMatricula(matricula);

        if (pessoa.isBloqueado()) {
            throw new ExcecaoEmprestimo("Nao e possivel emprestar: " + pessoa.getNome()
                    + " esta bloqueado(a). Resolva a pendencia pendente primeiro.");
        }

        // Polimorfismo: getLimiteEmprestimos() retorna 1 para Aluno e 3 para Professor
        int emprestimosAtivos = repEmprestimos.contarEmprestimosAtivos(matricula);
        if (emprestimosAtivos >= pessoa.getLimiteEmprestimos()) {
            throw new ExcecaoEmprestimo("Nao e possivel emprestar: " + pessoa.getNome()
                    + " atingiu o limite de " + pessoa.getLimiteEmprestimos()
                    + " emprestimo(s) ativo(s) permitido(s) para " + pessoa.getTipo() + ".");
        }

        Equipamento equipamento = repEquipamentos.buscarPorCodigo(codigoEquipamento);

        if (!equipamento.isDisponivel()) {
            throw new ExcecaoEmprestimo("O equipamento '" + equipamento.getNome()
                    + "' nao esta disponivel para emprestimo.");
        }

        equipamento.setDisponivel(false);
        equipamento.setPessoaEmPosse(pessoa);

        Emprestimo emprestimo = new Emprestimo(pessoa, equipamento);
        repEmprestimos.adicionar(emprestimo);
    }

    /**
     * Registra a devolucao de um equipamento emprestado.
     * Se houver problema informado, marca pendencia na pessoa e bloqueia.
     * Lanca ExcecaoEmprestimo se o ID nao for encontrado ou ja estiver finalizado.
     */
    public void registrarDevolucao(int idEmprestimo, String problema)
            throws ExcecaoEmprestimo {

        Emprestimo emprestimo = repEmprestimos.buscarAtivoPorId(idEmprestimo);

        emprestimo.setFinalizado(true);
        emprestimo.setDataHoraDevolucao(LocalDateTime.now());

        Equipamento equipamento = emprestimo.getEquipamento();
        equipamento.setDisponivel(true);
        equipamento.setPessoaEmPosse(null);

        if (problema != null && !problema.trim().isEmpty()) {
            equipamento.setProblemaRegistrado(problema);
            emprestimo.setProblemaRegistrado(problema);
            Pessoa pessoa = emprestimo.getPessoa();
            pessoa.setTemPendencia(true);
            pessoa.setBloqueado(true);
        }
    }

    /**
     * Retorna o id do ultimo emprestimo registrado, para exibir confirmacao no menu.
     */
    public int getIdUltimoEmprestimo() {
        List<Emprestimo> todos = repEmprestimos.listarTodos();
        if (todos.isEmpty()) return -1;
        return todos.get(todos.size() - 1).getId();
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return repEmprestimos.listarAtivos();
    }

    public List<Emprestimo> listarTodosEmprestimos() {
        return repEmprestimos.listarTodos();
    }

    /**
     * Gera um resumo de todas as transacoes ativas do sistema (emprestimos e reservas).
     * Usa a interface Transacao polimorficamente: o metodo imprime qualquer objeto
     * que implemente Transacao sem precisar saber se e Emprestimo ou ReservaSala.
     */
    public void imprimirTransacoesAtivas() {
        System.out.println("\n  -- Emprestimos ativos --");
        List<Emprestimo> emprestimos = repEmprestimos.listarAtivos();
        if (emprestimos.isEmpty()) {
            System.out.println("  Nenhum emprestimo ativo.");
        } else {
            for (Transacao t : emprestimos) {
                System.out.println("  " + t);
            }
        }

        System.out.println("\n  -- Reservas ativas --");
        List<ReservaSala> reservas = repReservas.listarAtivas();
        if (reservas.isEmpty()) {
            System.out.println("  Nenhuma reserva ativa.");
        } else {
            for (Transacao t : reservas) {
                System.out.println("  " + t);
            }
        }
    }

    // ========================= RESERVAS =========================

    /**
     * Realiza a reserva de uma sala para uma pessoa.
     * Verifica bloqueio, reserva ativa e disponibilidade da sala.
     * Lanca ExcecaoReserva, ExcecaoPessoa ou ExcecaoRecurso conforme o problema.
     */
    public void reservarSala(String matricula, String codigoSala)
            throws ExcecaoReserva, ExcecaoPessoa, ExcecaoRecurso {

        Pessoa pessoa = repPessoas.buscarPorMatricula(matricula);

        if (pessoa.isBloqueado()) {
            throw new ExcecaoReserva("Nao e possivel reservar: " + pessoa.getNome()
                    + " esta bloqueado(a). Resolva a pendencia pendente primeiro.");
        }
        if (repReservas.pessoaPossuiReservaAtiva(matricula)) {
            throw new ExcecaoReserva("Nao e possivel reservar: " + pessoa.getNome()
                    + " ja possui uma reserva ativa.");
        }

        Sala sala = repSalas.buscarPorCodigo(codigoSala);

        if (!sala.isDisponivel()) {
            throw new ExcecaoReserva("A sala '" + sala.getNome()
                    + "' nao esta disponivel para reserva.");
        }

        sala.setDisponivel(false);
        sala.setPessoaReserva(pessoa);

        ReservaSala reserva = new ReservaSala(pessoa, sala);
        repReservas.adicionar(reserva);
    }

    /**
     * Retorna o id da ultima reserva registrada, para exibir confirmacao no menu.
     */
    public int getIdUltimaReserva() {
        List<ReservaSala> todas = repReservas.listarTodos();
        if (todas.isEmpty()) return -1;
        return todas.get(todas.size() - 1).getId();
    }

    /**
     * Cancela uma reserva de sala ativa pelo ID e libera a sala.
     * Lanca ExcecaoReserva se a reserva nao existir ou ja estiver cancelada.
     */
    public void cancelarReserva(int idReserva) throws ExcecaoReserva {
        ReservaSala reserva = repReservas.buscarAtivaPorId(idReserva);
        reserva.setAtiva(false);
        Sala sala = reserva.getSala();
        sala.setDisponivel(true);
        sala.setPessoaReserva(null);
        repReservas.remover(reserva);
    }

    public List<ReservaSala> listarReservasAtivas() {
        return repReservas.listarAtivas();
    }

    public List<ReservaSala> listarTodasReservas() {
        return repReservas.listarTodos();
    }

    // ========================= AUXILIARES PRIVADOS =========================

    /**
     * Valida que nome e matricula nao estao vazios.
     * Lanca IllegalArgumentException se algum campo for nulo.
     * Lanca ExcecaoPessoa se algum campo estiver em branco.
     */
    private void validarCamposObrigatorios(String nome, String matricula) throws ExcecaoPessoa {
        if (nome == null || matricula == null) {
            throw new IllegalArgumentException("Nome e matricula nao podem ser nulos.");
        }
        if (nome.trim().isEmpty()) {
            throw new ExcecaoPessoa("O nome nao pode ser vazio.");
        }
        if (matricula.trim().isEmpty()) {
            throw new ExcecaoPessoa("A matricula nao pode ser vazia.");
        }
    }
}
