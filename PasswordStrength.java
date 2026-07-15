// 15-07-2026
// CA1 Question paper

import java.util.Scanner;

public class PasswordStrength {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner s = new Scanner(System.in);

        // Read password
        System.out.print("Enter Password: ");
        String password = s.nextLine();

        // Variables to check password conditions
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        // Check every character in the password
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            // Check uppercase
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }

            // Check lowercase
            if (Character.isLowerCase(ch)) {
                hasLower = true;
            }

            // Check digit
            if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        // Final validation
        if (password.length() >= 8 && hasUpper && hasLower && hasDigit) {
            System.out.println("Password is Valid");
        } else {
            System.out.println("Password is Invalid");
        }

        // Close Scanner
        s.close();
    }
}