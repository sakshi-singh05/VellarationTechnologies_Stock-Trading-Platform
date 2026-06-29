import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("Sakshi", 100000);

        Portfolio portfolio = new Portfolio();

        Stock apple = new Stock("Apple", 200);

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. Market Data");

            System.out.println("2. Buy Stock");

            System.out.println("3. Sell Stock");

            System.out.println("4. View Portfolio");

            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nStock : "
                            + apple.getName());

                    System.out.println("Price : ₹"
                            + apple.getPrice());

                    break;

                case 2:

                    System.out.print("Quantity to buy: ");

                    int buyQty = sc.nextInt();

                    double buyAmount =
                            buyQty * apple.getPrice();

                    if (buyAmount <= user.getBalance()) {

                        portfolio.buyStock(
                                apple.getName(),
                                buyQty
                        );

                        user.deductBalance(buyAmount);

                        System.out.println("Stock purchased.");

                    } else {

                        System.out.println("Insufficient balance.");
                    }

                    break;

                case 3:

                    System.out.print("Quantity to sell: ");

                    int sellQty = sc.nextInt();

                    portfolio.sellStock(
                            apple.getName(),
                            sellQty
                    );

                    user.addBalance(
                            sellQty * apple.getPrice()
                    );

                    System.out.println("Stock sold.");

                    break;

                case 4:

                    portfolio.displayPortfolio();

                    System.out.println(
                            "Balance : ₹"
                                    + user.getBalance()
                    );

                    break;

                case 5:

                    System.out.println("Thank You!");

                    sc.close();

                    return;

                default:

                    System.out.println("Invalid option.");
            }
        }
    }
}