package persistencia;

import modelo.Emprestimo;
import java.io.IOException;

public interface RepositorioEmprestimos {

    void salvar(Emprestimo emprestimo) throws IOException;
}
