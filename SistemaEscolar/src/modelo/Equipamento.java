package modelo;

import java.util.Objects;

/**
 * Representa um equipamento disponivel para emprestimo na instituicao.
 * E um tipo de Recurso com atributos especificos como descricao, registro de
 * problemas e referencia a pessoa que esta em posse do equipamento no momento.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Equipamento extends Recurso {

    private String descricao;
    private String problemaRegistrado;
    private Pessoa pessoaEmPosse;

    public Equipamento(String codigo, String nome, String descricao) {
        super(codigo, nome);
        this.descricao = descricao;
        this.problemaRegistrado = null;
        this.pessoaEmPosse = null;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getProblemaRegistrado() {
        return problemaRegistrado;
    }

    public void setProblemaRegistrado(String problema) {
        this.problemaRegistrado = problema;
    }

    public Pessoa getPessoaEmPosse() {
        return pessoaEmPosse;
    }

    public void setPessoaEmPosse(Pessoa pessoaEmPosse) {
        this.pessoaEmPosse = pessoaEmPosse;
    }

    @Override
    public String getTipoRecurso() {
        return "Equipamento";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Equipamento)) return false;
        Equipamento outro = (Equipamento) obj;
        return Objects.equals(getCodigo(), outro.getCodigo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCodigo());
    }

    @Override
    public String toString() {
        String base = super.toString() + " | " + descricao;
        if (pessoaEmPosse != null) {
            base += " | Em posse de: " + pessoaEmPosse.getNome();
        }
        if (problemaRegistrado != null) {
            base += " [PROBLEMA: " + problemaRegistrado + "]";
        }
        return base;
    }
}
