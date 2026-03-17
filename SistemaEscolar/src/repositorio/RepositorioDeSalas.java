package repositorio;

import excecao.ExcecaoRecurso;
import modelo.Sala;

import java.util.List;

/**
 * Interface que estende Repositorio com operacoes especificas para salas.
 * Define buscas por codigo e filtros de disponibilidade.
 *
 * @author Tiago, Guilherme, Maisa
 */
public interface RepositorioDeSalas extends Repositorio<Sala> {

    /**
     * Busca uma sala pelo codigo. Lanca ExcecaoRecurso se nao encontrada.
     */
    Sala buscarPorCodigo(String codigo) throws ExcecaoRecurso;

    /**
     * Verifica se ja existe sala com esse codigo.
     */
    boolean existeCodigo(String codigo);

    /**
     * Retorna apenas as salas disponiveis para reserva.
     */
    List<Sala> listarDisponiveis();
}
