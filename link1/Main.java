import interfaces.*;
import medieval.FabricaMedieval;
import futurista.FabricaFuturista;

public class Main {

    static void executarTema(String nomeTema, FabricaJogo fabrica) {
        System.out.println("=== Tema " + nomeTema + " ===");
        Personagem personagem = fabrica.criarPersonagem();
        Arma arma = fabrica.criarArma();
        personagem.exibirInfo();
        arma.exibirInfo();
        personagem.atacar();
        arma.usar();
        arma.guardar();
        System.out.println();
    }

    public static void main(String[] args) {
        executarTema("Medieval",  new FabricaMedieval());
        executarTema("Futurista", new FabricaFuturista());
    }
}
