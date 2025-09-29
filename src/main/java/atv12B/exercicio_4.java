package atv12B;

import java.util.Scanner;

public class exercicio_4 {
    public static void main(String[] args) {
        double base, altura, area;
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a base do triândulo: ");
        base = sc.nextDouble();

        Scanner sc2 = new Scanner(System.in);
        System.out.print("Escreva a altura do triângulo: ");
        altura = sc2.nextDouble();

        area = base * altura / 2;

        System.out.println("A área do triângulo é: " + area);
    }
}
