package modelo;

import java.util.Objects;

/**
 * Classe abstrata que representa uma pessoa cadastrada no sistema escolar.
 * Serve como base para os tipos concretos Aluno e Professor.
 * Define atributos e comportamentos comuns a qualquer pessoa do sistema.
 *
 * @author Tiago, Guilherme, Maisa
 */
public abstract class Pessoa {

    private String nome;
    private String matricula;
    private String email;
    private boolean bloqueado;
    private boolean temPendencia;

    public Pessoa(String nome, String matricula, String email) {
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
        this.bloqueado = false;
        this.temPendencia = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public boolean isTemPendencia() {
        return temPendencia;
    }

    public void setTemPendencia(boolean temPendencia) {
        this.temPendencia = temPendencia;
    }

    /**
     * Retorna o tipo da pessoa (ex: "Aluno", "Professor").
     * Cada subclasse deve sobrescrever esse metodo informando seu tipo.
     */
    public abstract String getTipo();

    /**
     * Retorna o limite maximo de emprestimos simultaneos permitidos para essa pessoa.
     * Alunos e professores podem ter limites diferentes.
     */
    public abstract int getLimiteEmprestimos();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Pessoa)) return false;
        Pessoa outro = (Pessoa) obj;
        return Objects.equals(matricula, outro.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    @Override
    public String toString() {
        String status = "";
        if (bloqueado) status += " [BLOQUEADO]";
        if (temPendencia) status += " [COM PENDENCIA]";
        return "[" + getTipo() + "] " + nome + " (Matricula: " + matricula + ")" + status;
    }
}
