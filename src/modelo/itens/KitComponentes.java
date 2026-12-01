package modelo.itens;

import modelo.multas.MultaIsenta;

public class KitComponentes extends ItemLaboratorio {

    public KitComponentes(String patrimonio, String descricao){
        super(patrimonio,descricao,new MultaIsenta());
    }

    @Override
    public int obterPrazo() {
        return 15;
    }

}
