import java.util.Scanner;

public class PasswordExtension {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] usernames = {"RaymondF", "JamesT", "LawrenceS"}; //Create arrays to store usernames and passwords
        String[] passwords = {"123456789", "Outdoors", "JeetMeJeetMe"};

        int usernameIndex = askForUsername(scanner, usernames);

        String accountName = usernames[usernameIndex];
        //Changed from int value of index in array to the String value of that password
        String correctPassword = passwords[usernameIndex]; // create a new String variable = position [index] in array passwords i.e., the corresponding password to the account based on username
        /** Current simple version uses matching indexes in parallel arrays.
         // Future improvement: create an Account class with username, password and balance,
         //then store accounts in an ArrayList<Account> for cleaner account management.
         **/

        boolean passwordConfirm = askForPassword(scanner, correctPassword, accountName);

    }

    /**
     * * Helper methods defined below
     */

    private static int askForUsername(Scanner scanner, String[] usernames) {
        String username;
        int index = -1; // default for not found as index's start at 0

        while (true) { //retry loop

            System.out.println("What is your username");
            username = scanner.nextLine().trim();

            for (int i = 0; i < usernames.length; i++) { //for loop to cycle through array

                if (usernames[i].equals(username)) { // if there is a matching username in the array to the one the user has entered THEN
                    index = i; //Set the index = to the corresponding number of the username in the array (i)
                    break; //Break out of FOR loop ONLY
                }
            }
            //Place after the for loop so the entire array gets checked first, and it only runs when a matching username has been found (FOR loop has been broken out of)
            if (index != -1) { // If the index IS = to a username found in the array THEN //Only runs if condition is met so if username matches
                return index; // Return the corresponding number of the username in the array, for 3 names it's 0,1 or 2 and returns out of the WHILE loop/method back to main
            }
            System.out.println("Username not found, please try again"); //Placed at the end so it runs last ONLY if the username entered DOES NOT match a username in the array
        } //end of retry loop
    }

    private static boolean askForPassword(Scanner scanner, String correctPassword, String accountName) {
        String userPassword;
        boolean passwordConfirmed = false;
        int passwordAttempts = 0;

        while (true) {
            System.out.println("Please enter your password");
            userPassword = scanner.nextLine().trim();

            if (userPassword.isEmpty()) {
                System.out.println("Please enter a valid password");
                continue;
            }

            while (!passwordConfirmed) {
                passwordAttempts++;

                if (userPassword.equals(correctPassword)) {
                    System.out.println("Welcome " + accountName + ", access granted attempt number " + passwordAttempts + ".");
                    passwordConfirmed = true;
                } else {
                    System.out.println("Access denied, please try again");
                    userPassword = scanner.nextLine();
                }
            }
            return true;
        }
    }
}








