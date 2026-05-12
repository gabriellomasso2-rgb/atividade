package ProjectDate.Example;

import java.util.Scanner;

public class project {
    static void main() {
        Scanner sc = new Scanner(System.in);
        date dat = new date();

        System.out.println("Qual seu nome: ");
        dat.name = sc.nextLine();

        System.out.println("Qual o preço do seu produto: ");
        dat.price = sc.nextDouble();

        System.out.println("Qual a quantidade: ");
        dat.quantity = sc.nextInt();

        System.out.println("Product data: TV, $"+dat.price+", "+dat.quantity+" Units, "+"Total: $"+dat.TotalValuerStock());

        dat.TotalValuerStock();
        System.out.println();

        System.out.println("Digite a quantidade que deseja adicionar ao estoque/(Quantidade): ");
        int Squantity = sc.nextInt();

        dat.AddProducts(Squantity);
        System.out.println();

        System.out.println("Digite a quantidade que deseja remover ao estoque/(Quantidade): ");
        int Rquantity = sc.nextInt();

        dat.RemoveProducts(Rquantity);
    }
}
