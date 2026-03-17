package repositorio;

import excecao.ExcecaoPessoa;
import modelo.Pessoa;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio responsavel por armazenar e recuperar objetos do tipo Pessoa.
 * Implementa RepositorioDePessoas adicionando buscas especificas por matricula.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class RepositorioPessoas implements RepositorioDePessoas {

    private ArrayList<Pessoa> pessoas;

    public RepositorioPessoas() {
        this.pessoas = new ArrayList<>();
    }

    @Override
    public void adicionar(Pessoa pessoa) {
        pessoas.add(pessoa);
    }

    @Override
    public void remover(Pessoa pessoa) {
        pessoas.remove(pessoa);
    }

    @Override
    public List<Pessoa> listarTodos() {
        return new ArrayList<>(pessoas);
    }

    /**
     * Busca uma pessoa pela matricula.
     * Lanca ExcecaoPessoa se nenhuma pessoa for encontrada.
     */
    @Override
    public Pessoa buscarPorMatricula(String matricula) throws ExcecaoPessoa {
        for (Pessoa p : pessoas) {
            if (p.getMatricula().equals(matricula)) {
                return p;
            }
        }
        throw new ExcecaoPessoa("Pessoa com matricula '" + matricula + "' nao encontrada.");
    }

    /**
     * Verifica se ja existe alguma pessoa cadastrada com essa matricula.
     */
    @Override
    public boolean existeMatricula(String matricula) {
        for (Pessoa p : pessoas) {
            if (p.getMatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }
}
