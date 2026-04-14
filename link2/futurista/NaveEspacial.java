package futurista;

import interfaces.Transporte;

public class NaveEspacial implements Transporte {

    @Override
    public void mover() {
        System.out.println("Nave Espacial acelera pelos cosmos!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Nave Espacial | Tipo: Espacial");
    }
}
