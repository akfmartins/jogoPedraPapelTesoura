import java.util.Random;
import java.util.Scanner;

public class PedraPapelTesoura {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      Random random = new Random();

      String[] opcoes = {"Pedra", "Papel", "Tesoura"};
        System.out.println("Escolha: Pedra, Papel ou Tesoura:");
        String jogador = scanner.nextLine().toLowerCase();

        int escolhaComputador = random.nextInt(3);
        String computador = opcoes[escolhaComputador].toLowerCase();

        System.out.println("Computador escolheu: " + computador);

        if (jogador.equals(computador)){
            System.out.println("Empate!");
        } else if ((jogador.equals("pedra") && computador.equals("tesoura")) ||
                   (jogador.equals("papel") && computador.equals("pedra")) ||
                   (jogador.equals("tesoura") && computador.equals("papel"))) {
            System.out.println("Você venceu!");
        } else if ((jogador.equals("pedra") && computador.equals("papel")) ||
                   (jogador.equals("papel") && computador.equals("tesoura")) ||
                   (jogador.equals("tesoura") && computador.equals("pedra"))) {
            System.out.println("Computador venceu!");
        } else {
            System.out.println("Entrada inválida! Por favor, escolha Pedra, Papel ou Tesoura.");
        }
        scanner.close();
   }

}