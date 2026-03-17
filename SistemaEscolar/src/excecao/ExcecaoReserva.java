package excecao;

/**
 * Excecao lancada quando ocorre algum problema relacionado a reservas de sala,
 * como tentar reservar uma sala ja ocupada ou cancelar uma reserva inexistente.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ExcecaoReserva extends ExcecaoSistema {

    public ExcecaoReserva(String mensagem) {
        super(mensagem);
    }

    public ExcecaoReserva(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
