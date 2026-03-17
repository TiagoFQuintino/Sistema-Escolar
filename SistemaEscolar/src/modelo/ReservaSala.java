package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa uma reserva de sala feita por uma pessoa no sistema.
 * Armazena quem reservou, qual sala, quando e se ainda esta ativa.
 * Implementa Transacao, garantindo padronizacao com Emprestimo.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ReservaSala implements Transacao {

    private static int contadorId = 1;

    private final int id;
    private final Pessoa pessoa;
    private final Sala sala;
    private final LocalDateTime dataHoraReserva;
    private boolean ativa;

    public ReservaSala(Pessoa pessoa, Sala sala) {
        this.id = contadorId++;
        this.pessoa = pessoa;
        this.sala = sala;
        this.dataHoraReserva = LocalDateTime.now();
        this.ativa = true;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public Pessoa getPessoa() {
        return pessoa;
    }

    public Sala getSala() {
        return sala;
    }

    public LocalDateTime getDataHoraReserva() {
        return dataHoraReserva;
    }

    @Override
    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    /**
     * Formata a data/hora da reserva para exibicao amigavel.
     */
    @Override
    public String getDataHoraFormatada() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHoraReserva.format(fmt);
    }

    @Override
    public String toString() {
        return "Reserva #" + id
                + " | " + pessoa.getNome() + " (" + pessoa.getTipo() + ")"
                + " | Sala: " + sala.getNome()
                + " | Data: " + getDataHoraFormatada()
                + (ativa ? " [ATIVA]" : " [CANCELADA]");
    }
}
