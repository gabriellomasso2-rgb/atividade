package atv12B;

import java.util.Scanner;

public class exercicio_6 {
    public static void main(String[] args) {
        double c, fa;
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a temperatura em graus celsius: ");
        c = sc.nextDouble();

        fa = (c * 9/5) + 32;
        System.out.printf("A temperatura em Fahrenheit é: %.1f%n", fa);
    }
}
