package repositorio;

import excecao.ExcecaoRecurso;
import modelo.Equipamento;

import java.util.List;

/**
 * Interface que estende Repositorio com operacoes especificas para equipamentos.
 * Define buscas e filtros por disponibilidade sem expor a implementacao concreta.
 *
 * @author Tiago, Guilherme, Maisa
 */
public interface RepositorioDeEquipamentos extends Repositorio<Equipamento> {

    /**
     * Busca um equipamento pelo codigo. Lanca ExcecaoRecurso se nao encontrado.
     */
    Equipamento buscarPorCodigo(String codigo) throws ExcecaoRecurso;

    /**
     * Verifica se ja existe equipamento com esse codigo.
     */
    boolean existeCodigo(String codigo);

    /**
     * Retorna apenas os equipamentos disponiveis para emprestimo.
     */
    List<Equipamento> listarDisponiveis();

    /**
     * Retorna apenas os equipamentos atualmente emprestados.
     */
    List<Equipamento> listarEmprestados();
}
