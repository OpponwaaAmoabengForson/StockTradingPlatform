import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        User user = new User("Investor", 10000);

        TradingSystem system = new TradingSystem(user);

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    system.displayStocks();
                    break;

                case 2:

                    System.out.print("Stock name: ");
                    String buyName = scanner.nextLine();

                    System.out.print("Quantity: ");
                    int buyQty = scanner.nextInt();

                    system.buyStock(buyName, buyQty);

                    break;

                case 3:

                    System.out.print("Stock name: ");
                    String sellName = scanner.nextLine();

                    System.out.print("Quantity: ");
                    int sellQty = scanner.nextInt();

                    system.sellStock(sellName, sellQty);

                    break;

                case 4:

                    system.showPortfolio();
                    break;

                case 5:

                    system.showBalance();
                    break;

                case 6:

                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:

                    System.out.println("Invalid option.");

            }

        }

    }

}