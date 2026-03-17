package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa um emprestimo de equipamento realizado por uma pessoa no sistema.
 * Armazena quem pegou, o que pegou, quando pegou e quando devolveu.
 * Implementa Transacao, garantindo padronizacao com ReservaSala.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Emprestimo implements Transacao {

    private static int contadorId = 1;

    private final int id;
    private final Pessoa pessoa;
    private final Equipamento equipamento;
    private final LocalDateTime dataHoraEmprestimo;
    private LocalDateTime dataHoraDevolucao;
    private boolean finalizado;
    private String problemaRegistrado;

    public Emprestimo(Pessoa pessoa, Equipamento equipamento) {
        this.id = contadorId++;
        this.pessoa = pessoa;
        this.equipamento = equipamento;
        this.dataHoraEmprestimo = LocalDateTime.now();
        this.finalizado = false;
        this.problemaRegistrado = null;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public Pessoa getPessoa() {
        return pessoa;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public LocalDateTime getDataHoraEmprestimo() {
        return dataHoraEmprestimo;
    }

    public LocalDateTime getDataHoraDevolucao() {
        return dataHoraDevolucao;
    }

    public void setDataHoraDevolucao(LocalDateTime dataHoraDevolucao) {
        this.dataHoraDevolucao = dataHoraDevolucao;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    @Override
    public boolean isAtiva() {
        return !finalizado;
    }

    public String getProblemaRegistrado() {
        return problemaRegistrado;
    }

    public void setProblemaRegistrado(String problema) {
        this.problemaRegistrado = problema;
    }

    /**
     * Formata a data/hora do emprestimo para exibicao amigavel.
     */
    @Override
    public String getDataHoraFormatada() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHoraEmprestimo.format(fmt);
    }

    /**
     * Formata a data/hora da devolucao para exibicao amigavel.
     */
    public String getDataHoraDevolucaoFormatada() {
        if (dataHoraDevolucao == null) return "Nao devolvido";
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataHoraDevolucao.format(fmt);
    }

    @Override
    public String toString() {
        return "Emprestimo #" + id
                + " | " + pessoa.getNome() + " (" + pessoa.getTipo() + ")"
                + " | Equip: " + equipamento.getNome()
                + " | Retirada: " + getDataHoraFormatada()
                + " | Devolucao: " + getDataHoraDevolucaoFormatada()
                + (problemaRegistrado != null ? " | PROBLEMA: " + problemaRegistrado : "");
    }
}
