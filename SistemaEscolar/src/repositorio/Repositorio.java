package repositorio;

import java.util.List;

/**
 * Interface generica que define as operacoes basicas de um repositorio.
 * Todo repositorio do sistema deve implementar essa interface,
 * garantindo padronizacao nas operacoes de armazenamento.
 *
 * @author Tiago, Guilherme, Maisa
 */
public interface Repositorio<T> {

    /**
     * Adiciona um objeto ao repositorio.
     *
     * @param objeto o objeto a ser armazenado
     */
    void adicionar(T objeto);

    /**
     * Remove um objeto do repositorio.
     *
     * @param objeto o objeto a ser removido
     */
    void remover(T objeto);

    /**
     * Retorna uma lista com todos os objetos armazenados.
     *
     * @return lista de objetos
     */
    List<T> listarTodos();
}
