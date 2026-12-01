package persistencia;

import modelo.Emprestimo;
import java.io.File;
import java.io.IOException;

public class RepositorioEmprestimosCSV
        implements RepositorioEmprestimos {

    private final File arquivo;

    public RepositorioEmprestimosCSV(File Arquivo) {
        this.arquivo = arquivo;
    }
    @Override
    public void salvar(Emprestimo emprestimo) throws IOException {

    }
}
