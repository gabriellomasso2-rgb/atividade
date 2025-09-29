package atv12B;

import java.util.Scanner;

public class exercicio_8 {
    public static void main(String[] args) {
        int n1, n2, rest, div;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        n1 = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);
        System.out.print("Digite outro número: ");
        n2 = sc.nextInt();

        div = n1 / n2;
        rest = n1 % n2;

        System.out.println("O resultado da divisão é: "+div + " e o resto é: "+rest);
    }
}
