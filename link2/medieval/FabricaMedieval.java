package medieval;

import interfaces.*;

public class FabricaMedieval implements FabricaJogo {

    @Override
    public Personagem criarPersonagem() {
        return new Cavaleiro();
    }

    @Override
    public Arma criarArma() {
        return new Espada();
    }

    @Override
    public Transporte criarTransporte() {
        return new Cavalo();
    }
}
