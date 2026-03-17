package repositorio;

import excecao.ExcecaoPessoa;
import modelo.Pessoa;

/**
 * Interface que estende Repositorio com operacoes especificas para pessoas.
 * Define buscas por matricula sem expor a implementacao concreta.
 *
 * @author Tiago, Guilherme, Maisa
 */
public interface RepositorioDePessoas extends Repositorio<Pessoa> {

    /**
     * Busca uma pessoa pela matricula.
     * Lanca ExcecaoPessoa se nao for encontrada.
     */
    Pessoa buscarPorMatricula(String matricula) throws ExcecaoPessoa;

    /**
     * Verifica se ja existe alguma pessoa com essa matricula.
     */
    boolean existeMatricula(String matricula);
}
