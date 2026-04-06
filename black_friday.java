import java.util.Scanner;

public class black_friday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorTotal, desconto = 0, valorFinal;
        int formaPagamento;

        System.out.print("Digite o preço total da venda: R$ ");
        valorTotal = sc.nextDouble();

        System.out.println("Código da forma de pagamento:");
        System.out.println("1 - À vista (em espécie)");
        System.out.println("2 - Cartão de débito");
        System.out.println("3 - Cartão de crédito");
        System.out.println("4 - PIX");
        System.out.print("Escolha a forma de pagamento: ");
        formaPagamento = sc.nextInt();

        switch (formaPagamento) {
            case 1:
                desconto = 10;
                break;
            case 2:
                desconto = 5;
                break;
            case 3:
                desconto = 3;
                break;
            case 4:
                desconto = 7.5;
                break;
            default:
                System.out.println("Forma de pagamento inválida!");
                sc.close();
                return;
        }

        valorFinal = valorTotal - (valorTotal * desconto / 100);

        System.out.println("Desconto aplicado: " + desconto + "%");
        System.out.println("Valor final a pagar: R$ " + valorFinal);

        sc.close();
    }
}