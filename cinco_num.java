import java.util.Scanner;

public class cinco_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1, n2, n3, n4, n5;

        System.out.print("Digite o 1º número: ");
        n1 = sc.nextInt();

        System.out.print("Digite o 2º número: ");
        n2 = sc.nextInt();

        System.out.print("Digite o 3º número: ");
        n3 = sc.nextInt();

        System.out.print("Digite o 4º número: ");
        n4 = sc.nextInt();

        System.out.print("Digite o 5º número: ");
        n5 = sc.nextInt();

        System.out.println("Números digitados:");
        System.out.println(n1);
        System.out.println(n2);
        System.out.println(n3);
        System.out.println(n4);
        System.out.println(n5);

        sc.close();
    }
}