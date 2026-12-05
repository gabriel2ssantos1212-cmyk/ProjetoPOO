package modelo.itens;

import modelo.multas.MultaFixa;

public class Notebook extends ItemLaboratorio {

    public Notebook(String patrimonio, String descricao){
        super(patrimonio,descricao,new MultaFixa(5));
    }

    @Override
    public int obterPrazo() {
        return 7;
    }

}
