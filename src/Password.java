import java.util.Scanner;
//Create menu to choose account creation
//Create accounts creation menu
//use arrayLists to store accounts (only temporary???) but find a way to manage real account storage
//Wrap in a Boolean loop like basketball

public class Password {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String password = askForPassword(scanner);
        String passwordConfirm = askForPasswordReenter(scanner);
        boolean passwordsMatch = checkPassword(scanner, password, passwordConfirm);

    }

    /**
     * * Helper methods defined below
     */

    private static String askForPassword(Scanner scanner) {
        String password;

        while (true) {
            System.out.println("What is your password");
            password = scanner.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Please enter a valid password");
                continue;
            }
            if (password.length() < 8) {
                System.out.println("Your password must be longer than 8 characters");
                continue;
            }
            return password;
        }
    }

    private static String askForPasswordReenter(Scanner scanner) {
        String passwordTwo;

        while (true) {
            System.out.println("Please re-enter your password");
            passwordTwo = scanner.nextLine().trim();

            if (passwordTwo.isEmpty()) {
                System.out.println("Please enter a valid password");
                continue;
            }
            if (passwordTwo.length() < 8) {
                System.out.println("Your password must be longer than 8 characters");
                continue;
            }
            return passwordTwo;
        }

    }

    private static boolean checkPassword(Scanner scanner, String password, String passwordConfirm) {
        boolean passwordConfirmed = false;
        int passwordAttempts = 0;

        while (!passwordConfirmed) { //Use ! here for flag as just while(passwordConfirmed) would say while false keep looping, so the condition fails and loop body is skipped to return passwordConfirmed - !  means while (not confirmed) so the loop runs properly
            passwordAttempts++; // means passwordAttempts = passwordAttempts + 1 - PUT INSIDE THE WHILE LOOP AS A WAY TO COUNT FAILED ATTEMPTS AND THE NUMBER INCREASES AFTER EACH LOOP

            if (password.equals(passwordConfirm)) {
                System.out.println("Access granted on attempt number " + passwordAttempts + ", the correct password is " + password);
                passwordConfirmed = true;
            } else {
                System.out.println("Access denied, please re-enter password");
                passwordConfirm = scanner.nextLine();
            }
        }
        return passwordConfirmed; //The error message for this line just means since the condition to exit this method is a true value, passwordConfirmed is ALWAYS true, since that's the only way to exit, so I could use return true; on this line instead
    }
}
