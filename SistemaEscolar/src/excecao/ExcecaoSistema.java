package excecao;

/**
 * Excecao base do sistema escolar. Todas as excecoes especificas
 * do projeto herdam desta classe, o que permite tratar erros
 * do sistema de forma generica quando necessario.
 *
 * @author Tiago, Guilherme, Maisa
 */
public class ExcecaoSistema extends Exception {

    public ExcecaoSistema(String mensagem) {
        super(mensagem);
    }

    public ExcecaoSistema(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
