import java.util.Scanner;

public class viagens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância da viagem em Km: ");
        double distancia = sc.nextDouble();

        double preco;

        if (distancia <= 200) {
            preco = distancia * 0.50;
        } else {
            preco = distancia * 0.45;
        }

        System.out.println("Distância: " + distancia + " Km");
        System.out.println("Valor da passagem: R$ " + preco);

        sc.close();
    }
}