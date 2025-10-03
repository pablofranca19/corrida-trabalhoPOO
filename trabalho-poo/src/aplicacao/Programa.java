package aplicacao;

import entities.Veiculo;

import java.util.Random;

public class Programa {
    public static void main(String[] args) {

        Veiculo policia =  new Veiculo(0,0);
        Veiculo ayrtonSenna = new Veiculo(0, 0);

        Random rdm = new Random();

        Boolean vencedor = false;

        while (vencedor != true) {
            System.out.println("-".repeat(30));
            policia.novaDistancia(rdm.nextInt(1,4));
            System.out.println(" ".repeat(policia.getDistanciaVeiculo()) + "🚓");
            ayrtonSenna.novaDistancia(rdm.nextInt(1,4));
            System.out.println(" ".repeat(ayrtonSenna.getDistanciaVeiculo()) + "🏎");
            System.out.println("-".repeat(30));
            System.out.println("");
            System.out.println("");


            if (policia.getDistanciaVeiculo() > 30) {
                vencedor = true;
                System.out.println("O vencedor foi o policial!");
            } else if (ayrtonSenna.getDistanciaVeiculo() > 30) {
                System.out.println("O vencedor foi o Senna!");
                vencedor = true;
            }
        }
    }
}
