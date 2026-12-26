import java.util.Scanner;

public class StockTradingPlateform {

    static Scanner sc = new Scanner(System.in);

    static String[] stockNames = {"Apple", "Google", "Amazon", "Microsoft"};
    static double[] stockPrices = {180, 150, 120, 200};
    static int[] quantity = new int[4];

    static double balance = 10000;

    // Show available stocks
    static void showStocks() {
        System.out.println("\n----- AVAILABLE STOCKS -----");

        for (int i = 0; i < stockNames.length; i++) {
            System.out.println((i + 1) + ". " + stockNames[i]
                    + " - $" + stockPrices[i]);
        }
    }

    // Buy stocks
    static void buyStock() {
        showStocks();

        System.out.print("\nEnter stock number: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > 4) {
            System.out.println("Invalid stock number!");
            return;
        }

        System.out.print("Enter quantity to buy: ");
        int amount = sc.nextInt();

        if (amount <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int index = choice - 1;
        double cost = stockPrices[index] * amount;

        if (cost <= balance) {
            balance = balance - cost;
            quantity[index] = quantity[index] + amount;

            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Not enough balance!");
        }
    }

    // Sell stocks
    static void sellStock() {
        showStocks();

        System.out.print("\nEnter stock number: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > 4) {
            System.out.println("Invalid stock number!");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        int amount = sc.nextInt();

        int index = choice - 1;

        if (amount <= 0) {
            System.out.println("Invalid quantity!");
        } else if (amount <= quantity[index]) {

            double money = stockPrices[index] * amount;

            balance = balance + money;
            quantity[index] = quantity[index] - amount;

            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("You do not have enough stocks!");
        }
    }

    // Show portfolio
    static void showPortfolio() {
        double total = 0;

        System.out.println("\n----- MY PORTFOLIO -----");

        for (int i = 0; i < stockNames.length; i++) {

            double value = quantity[i] * stockPrices[i];
            total = total + value;

            System.out.println(stockNames[i]
                    + " | Quantity: " + quantity[i]
                    + " | Value: $" + value);
        }

        System.out.println("------------------------");
        System.out.println("Portfolio Value: $" + total);
        System.out.println("Available Balance: $" + balance);
        System.out.println("Total Account Value: $" + (balance + total));
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println("     STOCK TRADING PLATFORM");
            System.out.println("==============================");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showStocks();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    showPortfolio();
                    break;

                case 5:
                    System.out.println("Your Balance: $" + balance);
                    break;

                case 6:
                    System.out.println("Thank you for using our platform!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}