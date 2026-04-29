import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Personagem personagem = new Personagem();

        int opcao;

        do {
            System.out.println("\nEscolha a ação:");
            System.out.println("1 - Ataque com Espada");
            System.out.println("2 - Ataque com Arco");
            System.out.println("3 - Ataque com Magia");
            System.out.println("0 - Fugir");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    personagem.setAtaque(new AtaqueEspada());
                    break;
                case 2:
                    personagem.setAtaque(new AtaqueArco());
                    break;
                case 3:
                    personagem.setAtaque(new AtaqueMagia());
                    break;
                case 0:
                    System.out.println("Player fugiu com sucesso.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    continue;
            }

            if (opcao != 0) {
                System.out.println("Player se prepara para atacar...");
                personagem.atacar();
            }

        } while (opcao != 0);

        scanner.close();
    }
}