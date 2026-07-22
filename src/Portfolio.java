import java.util.HashMap;

public class Portfolio {

    private HashMap<String, Integer> holdings;

    // Constructor
    public Portfolio() {
        holdings = new HashMap<>();
    }

    // Buy stock
    public void buyStock(String stockName, int quantity) {

        if (holdings.containsKey(stockName)) {
            holdings.put(stockName, holdings.get(stockName) + quantity);
        } else {
            holdings.put(stockName, quantity);
        }
    }

    // Sell stock
    public boolean sellStock(String stockName, int quantity) {

        if (!holdings.containsKey(stockName)) {
            return false;
        }

        int currentQuantity = holdings.get(stockName);

        if (quantity > currentQuantity) {
            return false;
        }

        if (quantity == currentQuantity) {
            holdings.remove(stockName);
        } else {
            holdings.put(stockName, currentQuantity - quantity);
        }

        return true;
    }
    // Display portfolio
    public void displayPortfolio() {

        if (holdings.isEmpty()) {
            System.out.println("Your portfolio is empty.");
            return;
        }

        System.out.println("\n===== YOUR PORTFOLIO =====");

        for (String stock : holdings.keySet()) {
            System.out.println(stock + " : " + holdings.get(stock) + " shares");
        }
    }
}
