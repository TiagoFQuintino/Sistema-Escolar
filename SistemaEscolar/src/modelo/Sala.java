package modelo;

import java.util.Objects;

/**
 * Representa uma sala que pode ser reservada na instituicao.
 * E um tipo de Recurso com atributo adicional de capacidade e
 * referencia a pessoa que realizou a reserva atual.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Sala extends Recurso {

    private int capacidade;
    private Pessoa pessoaReserva;

    public Sala(String codigo, String nome, int capacidade) {
        super(codigo, nome);
        this.capacidade = capacidade;
        this.pessoaReserva = null;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public Pessoa getPessoaReserva() {
        return pessoaReserva;
    }

    public void setPessoaReserva(Pessoa pessoaReserva) {
        this.pessoaReserva = pessoaReserva;
    }

    @Override
    public String getTipoRecurso() {
        return "Sala";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Sala)) return false;
        Sala outro = (Sala) obj;
        return Objects.equals(getCodigo(), outro.getCodigo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCodigo());
    }

    @Override
    public String toString() {
        String base = super.toString() + " | Capacidade: " + capacidade;
        if (pessoaReserva != null) {
            base += " | Reservada por: " + pessoaReserva.getNome();
        }
        return base;
    }
}
