import java.util.InputMismatchException;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String currency = askCurrency(scanner);
        double amountInGBP = askAmountInGBP(scanner);
        double exchangeRate = askExchangeRate(scanner);
        double exchangedAmount = calculateExchangedAmount(amountInGBP, exchangeRate);
        printExchangedAmountSummary(amountInGBP, exchangeRate, exchangedAmount, currency);

    }

    /**
     * * Helper methods defined below
     */

    private static String askCurrency(Scanner scanner) {
        String currency; //Declare outside loop so variable is accessible

        while (true) { //Retry loop
            System.out.println("What is the currency you'd like to exchange");
            currency = scanner.nextLine().trim();

            if (currency.isEmpty()) { //Guard to prevent empty user input
                System.out.println("Currency can't be blank.");
                continue; //Let user retry loop if input empty
            }
            if (!currency.matches("[a-zA-Z ]+")) {
                System.out.println("Please use letters and spaces only.");
                continue;
            }
            return currency; //Upon valid input exit the method and pass the name back to main
        }
    }

    private static double askAmountInGBP(Scanner scanner) {
        double amount;

        while (true) {
            try {
                System.out.println("How much money do you have in pounds?");
                amount = scanner.nextDouble();
                return amount;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a numerical amount");
                scanner.next();
            }
        }
    }

    private static double askExchangeRate(Scanner scanner) {
        double exchangeRate;

        while (true) {
            try {
                System.out.println("What is the exchange rate per £?");
                exchangeRate = scanner.nextDouble();
                return exchangeRate;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a numerical amount");
                scanner.next();
            }
        }
    }

    private static double calculateExchangedAmount(double amountInGBP, double exchangeRate) {
        double exchangedAmount = amountInGBP * exchangeRate;
        return exchangedAmount;
    }

    private static void printExchangedAmountSummary(double amountInGBP, double exchangeRate, double exchangedAmount, String currency) {
        System.out.printf(
                "You have: £%.2f%nThe exchange rate is: %.2f%nThis gives you: %.2f %s's%n",
                amountInGBP,
                exchangeRate,
                exchangedAmount,
                currency
        );
    }
}
