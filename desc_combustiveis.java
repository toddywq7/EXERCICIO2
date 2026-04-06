import java.util.Scanner;

public class desc_combustiveis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double litros, precoLitro, descontoPorLitro, valorBruto, valorDesconto, valorFinal;
        String tipo;

        System.out.print("Digite o tipo de combustível (A - Álcool / G - Gasolina): ");
        tipo = sc.nextLine().toUpperCase();

        System.out.print("Digite a quantidade de litros vendidos: ");
        litros = sc.nextDouble();

        if (tipo.equals("A")) {
            precoLitro = 2.89;
            if (litros <= 20) {
                descontoPorLitro = 0.03;
            } else {
                descontoPorLitro = 0.05;
            }
        } else if (tipo.equals("G")) {
            precoLitro = 4.95;
            if (litros <= 20) {
                descontoPorLitro = 0.04;
            } else {
                descontoPorLitro = 0.06;
            }
        } else {
            System.out.println("Tipo de combustível inválido!");
            sc.close();
            return;
        }

        valorBruto = litros * precoLitro;
        valorDesconto = valorBruto * descontoPorLitro;
        valorFinal = valorBruto - valorDesconto;

        System.out.println("Valor a pagar: R$ " + valorFinal);

        sc.close();
    }
}