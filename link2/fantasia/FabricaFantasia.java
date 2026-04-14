package fantasia;

import interfaces.*;

public class FabricaFantasia implements FabricaJogo {

    @Override
    public Personagem criarPersonagem() {
        return new Mago();
    }

    @Override
    public Arma criarArma() {
        return new Cajado();
    }

    @Override
    public Transporte criarTransporte() {
        return new Grifo();
    }
}
