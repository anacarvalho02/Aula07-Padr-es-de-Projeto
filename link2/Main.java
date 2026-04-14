import interfaces.*;
import medieval.FabricaMedieval;
import futurista.FabricaFuturista;
import fantasia.FabricaFantasia;

import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Map<String, FabricaJogo> FABRICAS = Map.of(
        "medieval",  new FabricaMedieval(),
        "futurista", new FabricaFuturista(),
        "fantasia",  new FabricaFantasia()
    );

    static void executarTema(FabricaJogo fabrica) {
        Personagem personagem = fabrica.criarPersonagem();
        Arma       arma       = fabrica.criarArma();
        Transporte transporte = fabrica.criarTransporte();

        personagem.exibirInfo();
        arma.exibirInfo();
        transporte.exibirInfo();
        personagem.atacar();
        arma.usar();
        transporte.mover();
        arma.guardar();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Temas disponíveis: " + FABRICAS.keySet());
        System.out.print("Escolha o tema: ");
        String entrada = scanner.nextLine().trim().toLowerCase();

        FabricaJogo fabrica = Optional.ofNullable(FABRICAS.get(entrada))
            .orElseThrow(() -> new IllegalArgumentException("Tema inválido: " + entrada));

        executarTema(fabrica);
        scanner.close();
    }
}
