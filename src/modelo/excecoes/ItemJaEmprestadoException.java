package modelo.excecoes;

public class ItemJaEmprestadoException extends RuntimeException{
    
    public ItemJaEmprestadoException(String mensagem) {
        super(mensagem);
    }
}
