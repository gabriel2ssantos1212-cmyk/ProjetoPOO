package interfacegrafica;

import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import servico.sistema.ServicoEmprestimos;

public class JanelaPrincipal extends BorderPane {

    private final ServicoEmprestimos servico;
    private final MenuPrincipal menu;

    public JanelaPrincipal(ServicoEmprestimos servico) {
        this.servico = servico;

        this.menu = new MenuPrincipal(this, servico);
        setCenter(menu);
    }


    public void mostrarTela(Node tela) {
        setCenter(tela);
    }
}