package repositorio;

import excecao.ExcecaoEmprestimo;
import modelo.Emprestimo;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio responsavel por armazenar e recuperar objetos do tipo Emprestimo.
 * Implementa a interface Repositorio e adiciona buscas e filtros especificos.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class RepositorioEmprestimos implements Repositorio<Emprestimo> {

    private ArrayList<Emprestimo> emprestimos;

    public RepositorioEmprestimos() {
        this.emprestimos = new ArrayList<>();
    }

    @Override
    public void adicionar(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    @Override
    public void remover(Emprestimo emprestimo) {
        emprestimos.remove(emprestimo);
    }

    @Override
    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(emprestimos);
    }

    /**
     * Busca um emprestimo ativo pelo seu ID.
     * Lanca ExcecaoEmprestimo se nao for encontrado ou ja estiver finalizado.
     */
    public Emprestimo buscarAtivoPorId(int id) throws ExcecaoEmprestimo {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == id && !e.isFinalizado()) {
                return e;
            }
        }
        throw new ExcecaoEmprestimo("Emprestimo #" + id + " nao encontrado ou ja finalizado.");
    }

    /**
     * Retorna apenas os emprestimos que ainda estao ativos (nao finalizados).
     */
    public List<Emprestimo> listarAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (!e.isFinalizado()) {
                ativos.add(e);
            }
        }
        return ativos;
    }

    /**
     * Conta quantos emprestimos ativos a pessoa com essa matricula possui no momento.
     */
    public int contarEmprestimosAtivos(String matricula) {
        int count = 0;
        for (Emprestimo e : emprestimos) {
            if (!e.isFinalizado() && e.getPessoa().getMatricula().equals(matricula)) {
                count++;
            }
        }
        return count;
    }
}
