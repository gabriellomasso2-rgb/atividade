package atv12B;

import java.util.Scanner;

public class exercicio_1 {
    public static void main(String[] args) {
        int n1, n2, result;

        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o primeiro número: ");
        n1 = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);
        System.out.print("Insira o primeiro número: ");
        n2 = sc.nextInt();

        result = n1 + n2;

        System.out.println("A soma dos dois números é: " + result);
    }
}
