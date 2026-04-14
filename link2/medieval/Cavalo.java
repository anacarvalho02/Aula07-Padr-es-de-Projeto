package medieval;

import interfaces.Transporte;

public class Cavalo implements Transporte {

    @Override
    public void mover() {
        System.out.println("Cavalo galopa pela planície!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Cavalo | Tipo: Terrestre");
    }
}
