package atv12B;

import java.util.Scanner;

public class exercicio_9 {
    public static void main(String[] args) {
        int age, months;
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a sua idade: ");
        age = sc.nextInt();

        months = age * 12;

        System.out.println(age + " anos são " + months + " meses.");

    }
}
