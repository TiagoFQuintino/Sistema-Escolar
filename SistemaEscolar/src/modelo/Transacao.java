package modelo;

/**
 * Interface que representa uma transacao registrada no sistema escolar.
 * Implementada por classes que registram operacoes com data/hora e estado ativo,
 * como emprestimos de equipamentos e reservas de salas.
 *
 * @author Tiago, Guilherme, Maisa
 */
public interface Transacao {

    /**
     * Retorna o identificador unico da transacao.
     */
    int getId();

    /**
     * Retorna a pessoa envolvida na transacao.
     */
    Pessoa getPessoa();

    /**
     * Indica se a transacao ainda esta ativa (nao finalizada/cancelada).
     */
    boolean isAtiva();

    /**
     * Retorna a data/hora da transacao formatada para exibicao.
     */
    String getDataHoraFormatada();
}
