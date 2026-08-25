import java.util.Scanner;
import java.util.InputMismatchException;

public class HowManyDays {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int month = getMonth (scanner);

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                System.out.println("");
            }
        }

    }

    /**
     * Helper methods defined below
     */

    private static int getMonth (Scanner scanner) {
        int userMonth;

        while (true) {
            try {

                System.out.println("Please choose a month from 1 (January) to 12 (December)");
                userMonth = scanner.nextInt();

                if (userMonth < 1 || userMonth > 12) {
                    System.out.println("Please enter a number between 1 and 12");
                    continue;

                }

                return userMonth;

            } catch (InputMismatchException e ) {
                System.out.println("Please choose a month between 1 and 12");
                scanner.next();
            }
        }
    }
}
//arrays or switch