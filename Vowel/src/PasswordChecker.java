import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter password");
        String password = scanner.nextLine();

        if (isStrongPassword(password)) {
            System.out.println("Strong");
        } else {
            System.out.println("Weak");
        }
    }

    public static boolean isStrongPassword(String password) {
        if (password.length() < 8) return false;

        boolean hasDigit = false;
        boolean hasUpper = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) hasDigit = true;
            if (Character.isUpperCase(c)) hasUpper = true;
        }

        return hasDigit && hasUpper;
    }
}