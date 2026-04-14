package fantasia;

import interfaces.Personagem;

public class Mago implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Mago ataca lançando feitiços com seu Cajado!");
    }

    @Override
    public void defender() {
        System.out.println("Mago conjura barreira mágica!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Mago | Tema: Fantasia");
    }
}
