package excecao;

/**
 * Excecao lancada quando ha problemas relacionados a pessoas no sistema,
 * como matricula duplicada ou pessoa nao encontrada.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ExcecaoPessoa extends ExcecaoSistema {

    public ExcecaoPessoa(String mensagem) {
        super(mensagem);
    }

    public ExcecaoPessoa(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
