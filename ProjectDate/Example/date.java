package ProjectDate.Example;

public class date {

    public String name;
    public double price;
    public int quantity;

    public double TotalValuerStock() {
        return (price * quantity);

    }

    public void AddProducts(int Quantity) {
        quantity += Quantity;

        System.out.println("Product data: TV, $" + price + ", " + quantity + " Units, " + "Total: $" + TotalValuerStock());

    }

    public void RemoveProducts(int Quantity) {
        quantity -= Quantity;

        System.out.println("Product data: TV, $" + price + ", " + quantity + " Units, " + "Total: $" + TotalValuerStock());
    }
}

