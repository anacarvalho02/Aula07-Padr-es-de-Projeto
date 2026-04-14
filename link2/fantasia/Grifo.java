package fantasia;

import interfaces.Transporte;

public class Grifo implements Transporte {

    @Override
    public void mover() {
        System.out.println("Grifo voa majestosamente pelos céus!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Grifo | Tipo: Aéreo");
    }
}
