package repositorio;

import excecao.ExcecaoRecurso;
import modelo.Sala;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio responsavel por armazenar e recuperar objetos do tipo Sala.
 * Implementa RepositorioDeSalas adicionando buscas especificas por codigo.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class RepositorioSalas implements RepositorioDeSalas {

    private ArrayList<Sala> salas;

    public RepositorioSalas() {
        this.salas = new ArrayList<>();
    }

    @Override
    public void adicionar(Sala sala) {
        salas.add(sala);
    }

    @Override
    public void remover(Sala sala) {
        salas.remove(sala);
    }

    @Override
    public List<Sala> listarTodos() {
        return new ArrayList<>(salas);
    }

    /**
     * Busca uma sala pelo seu codigo identificador.
     * Lanca ExcecaoRecurso se nenhuma sala for encontrada.
     */
    @Override
    public Sala buscarPorCodigo(String codigo) throws ExcecaoRecurso {
        for (Sala s : salas) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        throw new ExcecaoRecurso("Sala com codigo '" + codigo + "' nao encontrada.");
    }

    /**
     * Verifica se ja existe uma sala com esse codigo.
     */
    @Override
    public boolean existeCodigo(String codigo) {
        for (Sala s : salas) {
            if (s.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retorna apenas as salas disponiveis para reserva.
     */
    @Override
    public List<Sala> listarDisponiveis() {
        List<Sala> disponiveis = new ArrayList<>();
        for (Sala s : salas) {
            if (s.isDisponivel()) {
                disponiveis.add(s);
            }
        }
        return disponiveis;
    }
}
