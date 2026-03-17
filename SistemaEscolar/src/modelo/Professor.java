package modelo;

/**
 * Representa um professor da instituicao.
 * E um tipo de Pessoa com o atributo adicional de departamento.
 * Professores tem limite maior de emprestimos por terem mais responsabilidade academica.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class Professor extends Pessoa {

    private String departamento;

    public Professor(String nome, String matricula, String email, String departamento) {
        super(nome, matricula, email);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + " | Depto: " + departamento;
    }
}
