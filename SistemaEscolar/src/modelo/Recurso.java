package modelo;

/**
 * Classe abstrata que representa um recurso disponivel para uso no sistema escolar.
 * Serve como base para os tipos concretos Equipamento e Sala.
 * Todo recurso tem um codigo identificador, nome e estado de disponibilidade.
 *
 * @author Tiago, Guilherme, Maisa
 */
public abstract class Recurso {

    private String codigo;
    private String nome;
    private boolean disponivel;

    public Recurso(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Retorna uma descricao do tipo de recurso (ex: "Equipamento", "Sala").
     */
    public abstract String getTipoRecurso();

    @Override
    public String toString() {
        return "[" + getTipoRecurso() + "] " + codigo + " - " + nome
                + " (" + (disponivel ? "Disponivel" : "Indisponivel") + ")";
    }
}
