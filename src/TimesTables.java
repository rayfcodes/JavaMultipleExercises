import java.util.Scanner;
import java.util.InputMismatchException;

public class TimesTables {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int numChoice = askNumberChoice(scanner);
        printTimesTable(numChoice);


    }

    /**
     * * Helper methods defined below
     */

    private static int askNumberChoice(Scanner scanner) {
        while (true) {
            try {
                System.out.println("Please choose one of the following numbers: " +
                        "\n2 for 2" +
                        "\n5 for 5" +
                        "\n7 for 7");
                int numChoice = scanner.nextInt();

                if (numChoice != 2 && numChoice != 5 && numChoice != 7) {
                    System.out.println("Please choose 2, 5 or 7");
                    continue;
                }
                return numChoice;
            } catch (InputMismatchException e) {
                System.out.println("Please enter 2, 5 or 7");
                scanner.next();
            }
        }
    }

    private static void printTimesTable(int numChoice) {
        for (int i = 1; i <= 12; i++) {
            System.out.println(numChoice + " multiplied by " + i + " is equal to " + (numChoice * i));
        }
    }
}
