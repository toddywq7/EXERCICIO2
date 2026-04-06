import java.util.Scanner;

public class maior_menor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();

        System.out.print("Digite o terceiro número: ");
        int num3 = sc.nextInt();

        int maior = num1;
        int menor = num1;

        // Verificando o maior
        if (num2 > maior) {
            maior = num2;
        }
        if (num3 > maior) {
            maior = num3;
        }

        // Verificando o menor
        if (num2 < menor) {
            menor = num2;
        }
        if (num3 < menor) {
            menor = num3;
        }

        int soma = num1 + num2 + num3;
        int media = soma / 3;

        System.out.println("**********");
        System.out.println("maior = " + maior);
        System.out.println("menor = " + menor);
        System.out.println("soma = " + soma);
        System.out.println("media = " + media);

        sc.close();
    }
}