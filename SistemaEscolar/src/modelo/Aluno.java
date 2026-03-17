package modelo;

/**
 * Representa um aluno matriculado na instituicao.
 * E um tipo de Pessoa com o atributo adicional de curso.
 * Alunos podem ter no maximo 1 emprestimo ativo por vez.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Aluno extends Pessoa {

    private String curso;

    public Aluno(String nome, String matricula, String email, String curso) {
        super(nome, matricula, email);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }

    @Override
    public int getLimiteEmprestimos() {
        return 1;
    }

    @Override
    public String toString() {
        return super.toString() + " | Curso: " + curso;
    }
}
