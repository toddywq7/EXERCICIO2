import java.util.Scanner;

public class multa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a velocidade em Km/h: ");
        int velocidade = scanner.nextInt();

        int limite = 80;

        if (velocidade > limite) {
            int excedeu = velocidade - limite;
            double multa = excedeu * 50.0;

            System.out.println("Limite = " + limite + "Km/h");
            System.out.println("Excedeu " + excedeu + "Km/h");
            System.out.println("multa = " + excedeu + "Km/h * R$ 50,00");
            System.out.println("Valor da multa: R$ " + multa);
        } else {
            System.out.println("Dentro do limite de velocidade. Sem multa.");
        }

        scanner.close();
    }
}