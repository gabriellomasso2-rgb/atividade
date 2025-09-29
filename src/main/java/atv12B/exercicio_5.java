package atv12B;

import java.util.Scanner;

public class exercicio_5 {
    public static void main(String[] args) {
        double salary, newSalary, sa;
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o salário atual do funcionário: ");
        salary = sc.nextDouble();

        sa = salary;
        newSalary = salary * 0.1;
        salary = sa+newSalary;

        System.out.println("O novo salário será: " + salary);
    }
}
