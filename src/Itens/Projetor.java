package itens;

import Multas.MultaProgressiva;

public class Projetor extends ItemLaboratorio {

    public Projetor(String patrimonio, String descricao){
        super(patrimonio,descricao,new MultaProgressiva(10));
    }

    @Override
    public int obterPrazo() {
        return 2;
    }

}
