package atv12B;

import java.util.Scanner;

public class exercicio_10 {
    public static void main(String[] args) {
        double n1, n2 , n3, ari;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        n1 = sc.nextDouble();

        Scanner sc2 = new Scanner(System.in);
        System.out.print("Digite o segundo número: ");
        n2 = sc.nextDouble();

        Scanner sc3 = new Scanner(System.in);
        System.out.print("Digite o terceiro número: ");
        n3 = sc.nextDouble();

        ari = n1 + n2 + n3 /3;
        System.out.printf("A média aritmética entre os números é: %.4f%n",ari);
    }
}
