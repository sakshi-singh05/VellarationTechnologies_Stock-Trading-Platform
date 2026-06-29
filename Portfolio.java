import java.util.HashMap;

public class Portfolio {

    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String stockName, int quantity) {

        holdings.put(
                stockName,
                holdings.getOrDefault(stockName, 0) + quantity
        );
    }

    public void sellStock(String stockName, int quantity) {

        if (holdings.containsKey(stockName)) {

            int current = holdings.get(stockName);

            if (current >= quantity) {

                holdings.put(stockName, current - quantity);

            } else {

                System.out.println("Not enough shares.");
            }

        } else {

            System.out.println("Stock not found.");
        }
    }

    public void displayPortfolio() {

        System.out.println("\n===== Portfolio =====");

        for (String stock : holdings.keySet()) {

            System.out.println(
                    stock + " : " + holdings.get(stock)
            );
        }
    }
}
