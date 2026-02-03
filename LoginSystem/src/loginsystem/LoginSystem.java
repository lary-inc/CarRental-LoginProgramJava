package loginsystem;
import java.io.Console;
import java.util.Scanner;

public class LoginSystem {
    public static void login(Scanner userInput, Console inputConsole) {
        String validUsername, validPassword, userName, password;
        int numberOfAttempts;
        boolean isLoggedIn;

        validUsername = "Netadmin";
        validPassword = "Pass123";
        numberOfAttempts = 3;
        isLoggedIn = false;

        for (int i = 1; i <= numberOfAttempts; i++) {
            System.out.println("\nAttempt " + i + " of " + numberOfAttempts);
            System.out.print("Enter Username: ");
            userName = userInput.nextLine();
            password = "";

            if (inputConsole != null) {
                char[] passwordCharacters = inputConsole.readPassword("Enter Password: ");
                password = String.valueOf(passwordCharacters);
            } else {
                System.out.print("Enter Password: ");
                password = userInput.nextLine();
            }
            if (userName.equals(validUsername) && password.equals(validPassword)) {

                System.out.println(
                        "Login Successful!\nWelcome onboard, " + userName + "."
                );
                isLoggedIn = true;
                break;
            } else {
                System.out.println("Incorrect username or password.");
                System.out.println(
                        "Remaining attempts: " + (numberOfAttempts - i)
                );
            }
        }
        if (!isLoggedIn) {
            System.out.println(
                    "\nAccount locked up due to many failed attempts."
            );
        }
    }

    public static void main(String[] args) {
        try (Scanner userInput = new Scanner(System.in)) {
            Console inputConsole = System.console();
            login(userInput, inputConsole);
            userInput.close();
        }
    }
}
