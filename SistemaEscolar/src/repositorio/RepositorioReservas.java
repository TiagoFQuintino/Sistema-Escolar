package repositorio;

import excecao.ExcecaoReserva;
import modelo.ReservaSala;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio responsavel por armazenar e recuperar objetos do tipo ReservaSala.
 * Implementa a interface Repositorio e adiciona buscas e filtros especificos.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class RepositorioReservas implements Repositorio<ReservaSala> {

    private ArrayList<ReservaSala> reservas;

    public RepositorioReservas() {
        this.reservas = new ArrayList<>();
    }

    @Override
    public void adicionar(ReservaSala reserva) {
        reservas.add(reserva);
    }

    @Override
    public void remover(ReservaSala reserva) {
        reservas.remove(reserva);
    }

    @Override
    public List<ReservaSala> listarTodos() {
        return new ArrayList<>(reservas);
    }

    /**
     * Busca uma reserva ativa pelo seu ID.
     * Lanca ExcecaoReserva se nao for encontrada ou ja estiver cancelada.
     */
    public ReservaSala buscarAtivaPorId(int id) throws ExcecaoReserva {
        for (ReservaSala r : reservas) {
            if (r.getId() == id && r.isAtiva()) {
                return r;
            }
        }
        throw new ExcecaoReserva("Reserva #" + id + " nao encontrada ou ja cancelada.");
    }

    /**
     * Retorna apenas as reservas que ainda estao ativas.
     */
    public List<ReservaSala> listarAtivas() {
        List<ReservaSala> ativas = new ArrayList<>();
        for (ReservaSala r : reservas) {
            if (r.isAtiva()) {
                ativas.add(r);
            }
        }
        return ativas;
    }

    /**
     * Verifica se a pessoa com a matricula informada possui reserva ativa.
     */
    public boolean pessoaPossuiReservaAtiva(String matricula) {
        for (ReservaSala r : reservas) {
            if (r.isAtiva() && r.getPessoa().getMatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }
}
