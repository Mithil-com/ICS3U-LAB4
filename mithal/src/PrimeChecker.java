import java.util.Scanner;
public class PrimeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number");
        int a = scanner.nextInt();
        System.out.println(a + " is " + isPrime(a));
        scanner.close();
    }

    public static String isPrime(int a) {
        if (a <= 1) {
            return "Cannot be Prime";
        }
        int count = 0;
        for (int i = 1; i <= a; i++) {
            if (a % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            return "Prime";
        } else {
            return "not Prime";
        }
    }
}

























