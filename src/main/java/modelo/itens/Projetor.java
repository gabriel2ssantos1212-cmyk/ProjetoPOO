package modelo.itens;

import modelo.multas.MultaProgressiva;

public class Projetor extends ItemLaboratorio {

    public Projetor(String patrimonio, String descricao){
        super(patrimonio,descricao,new MultaProgressiva(10,5));
    }

    @Override
    public int obterPrazo() {
        return 2;
    }

}
