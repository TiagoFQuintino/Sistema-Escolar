package repositorio;

import excecao.ExcecaoRecurso;
import modelo.Equipamento;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio responsavel por armazenar e recuperar objetos do tipo Equipamento.
 * Implementa RepositorioDeEquipamentos adicionando buscas especificas por codigo.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class RepositorioEquipamentos implements RepositorioDeEquipamentos {

    private ArrayList<Equipamento> equipamentos;

    public RepositorioEquipamentos() {
        this.equipamentos = new ArrayList<>();
    }

    @Override
    public void adicionar(Equipamento equipamento) {
        equipamentos.add(equipamento);
    }

    @Override
    public void remover(Equipamento equipamento) {
        equipamentos.remove(equipamento);
    }

    @Override
    public List<Equipamento> listarTodos() {
        return new ArrayList<>(equipamentos);
    }

    /**
     * Busca um equipamento pelo seu codigo identificador.
     * Lanca ExcecaoRecurso se nenhum equipamento for encontrado.
     */
    @Override
    public Equipamento buscarPorCodigo(String codigo) throws ExcecaoRecurso {
        for (Equipamento e : equipamentos) {
            if (e.getCodigo().equals(codigo)) {
                return e;
            }
        }
        throw new ExcecaoRecurso("Equipamento com codigo '" + codigo + "' nao encontrado.");
    }

    /**
     * Verifica se ja existe um equipamento com esse codigo.
     */
    @Override
    public boolean existeCodigo(String codigo) {
        for (Equipamento e : equipamentos) {
            if (e.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna apenas os equipamentos que estao disponiveis para emprestimo.
     */
    @Override
    public List<Equipamento> listarDisponiveis() {
        List<Equipamento> disponiveis = new ArrayList<>();
        for (Equipamento e : equipamentos) {
            if (e.isDisponivel()) {
                disponiveis.add(e);
            }
        }
        return disponiveis;
    }

    /**
     * Retorna apenas os equipamentos que estao atualmente emprestados.
     */
    @Override
    public List<Equipamento> listarEmprestados() {
        List<Equipamento> emprestados = new ArrayList<>();
        for (Equipamento e : equipamentos) {
            if (!e.isDisponivel()) {
                emprestados.add(e);
            }
        }
        return emprestados;
    }
}
