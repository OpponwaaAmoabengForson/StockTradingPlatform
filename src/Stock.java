public class Stock {

    private String name;
    private double price;

    // Constructor
    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Get stock name
    public String getName() {
        return name;
    }

    // Get stock price
    public double getPrice() {
        return price;
    }

    // Display stock details
    public void displayStock() {
        System.out.printf("%-10s : $%.2f%n", name, price);
    }
}