import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("******************************");
        System.out.print("Informe o número da tabuada: ");
        numero = sc.nextInt();
        System.out.println("******************************");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + numero + " = " + (i * numero));
        }

        sc.close();
    }
}