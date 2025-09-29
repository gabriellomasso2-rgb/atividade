package atv12B;

import java.util.Scanner;

public class exercicio_7 {
    public static void main(String[] args) {
        int hours, days;
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a quantidade de dias: ");
        days = sc.nextInt();

        hours = days*24;

        System.out.print(days+" Dias são "+hours+ " Horas. ");
    }
}
