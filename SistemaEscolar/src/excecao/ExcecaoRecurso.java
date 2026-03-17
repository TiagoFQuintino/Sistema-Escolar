package excecao;

/**
 * Excecao lancada quando ha problemas relacionados a recursos do sistema
 * (equipamentos ou salas), como codigo duplicado ou recurso nao encontrado.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ExcecaoRecurso extends ExcecaoSistema {

    public ExcecaoRecurso(String mensagem) {
        super(mensagem);
    }

    public ExcecaoRecurso(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
