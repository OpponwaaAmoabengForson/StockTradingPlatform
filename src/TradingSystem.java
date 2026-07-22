import java.util.ArrayList;

public class TradingSystem {

    private ArrayList<Stock> stocks;
    private User user;
    private Portfolio portfolio;

    // Constructor
    public TradingSystem(User user) {
        this.user = user;
        this.portfolio = new Portfolio();
        this.stocks = new ArrayList<>();

        // Available stocks
        stocks.add(new Stock("Apple", 180));
        stocks.add(new Stock("Google", 150));
        stocks.add(new Stock("Tesla", 250));
        stocks.add(new Stock("Amazon", 170));
    }

    // Display all stocks
    public void displayStocks() {

        System.out.println("\n===== AVAILABLE STOCKS =====");

        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    // Find stock
    private Stock findStock(String name) {

        for (Stock stock : stocks) {

            if (stock.getName().equalsIgnoreCase(name)) {
                return stock;
            }

        }

        return null;
    }

    // Buy stock
    public void buyStock(String stockName, int quantity) {

        Stock stock = findStock(stockName);

        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (user.withdraw(totalCost)) {

            portfolio.buyStock(stockName, quantity);

            System.out.println("Purchase successful!");

        } else {

            System.out.println("Insufficient balance.");

        }

    }

    // Sell stock
    public void sellStock(String stockName, int quantity) {

        Stock stock = findStock(stockName);

        if (stock == null) {
            System.out.println("Stock not found.");
            return;
        }

        if (portfolio.sellStock(stockName, quantity)) {

            double money = stock.getPrice() * quantity;

            user.deposit(money);

            System.out.println("Sale successful!");

        } else {

            System.out.println("You don't own enough shares.");

        }

    }

    public void showPortfolio() {
        portfolio.displayPortfolio();
    }

    public void showBalance() {
        user.displayBalance();
    }

}