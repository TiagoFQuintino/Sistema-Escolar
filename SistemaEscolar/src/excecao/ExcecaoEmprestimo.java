package excecao;

/**
 * Excecao lancada quando ocorre algum problema relacionado a emprestimos,
 * como tentar emprestar equipamento ja emprestado ou usuario bloqueado.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ExcecaoEmprestimo extends ExcecaoSistema {

    public ExcecaoEmprestimo(String mensagem) {
        super(mensagem);
    }

    public ExcecaoEmprestimo(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
