import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Seja bem vindo ao calculador de médias! \n");

        System.out.print("Carregando");
        for (int i = 0; i < 6; i++) {
            System.out.print(".");
            Thread.sleep(500);
        }

        String nome;
        while (true) {
            System.out.print("\n\nDigite o nome do aluno:");
            nome = scanner.nextLine().trim();

            if (nome.matches("[\\p{L} ]+")) {
                break;
            } else {
                System.out.println("Nome inválido. Por favor, insira apenas letras e espaços.");
            }
        }

        Float nota1;
        while (true) {
            System.out.print("Digite a primeira nota de " + nome + ":");
            nota1 = scanner.nextFloat();

            if (nota1 >= 0 && nota1 <= 10) {
                break;
            } else {
                System.out.println("Nota inválida. Por favor, insira uma nota entre 0 e 10.");
            }
        }

        Float nota2;
        while (true) {
            System.out.print("Digite a segunda nota de " + nome + ":");
            nota2 = scanner.nextFloat();

            if (nota2 >= 0 && nota2 <= 10) {
                break;
            } else {
                System.out.println("Nota inválida. Por favor, insira uma nota entre 0 e 10.");
            }
        }

        Float media = ((nota1 + nota2) / 2);

        System.out.print("\nCalculando a média final");
        for (int i = 0; i < 6; i++) {
            System.out.print(".");
            Thread.sleep(500);
        }

        System.out.printf("\n\nA média final é de %.2f%n", media);

        if (media >= 7) {
            System.out.println("Ele esta aprovado");
        } else {
            System.out.println("Ele esta reprovado");
        }

        scanner.close();
    }
}