import java.util.Scanner;
public class BMIcalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What is your weight");
        double a = scanner.nextDouble();
        System.out.println("What is your height");
        double b = scanner.nextDouble();

        double bmi = calculateBMI(a, b);

        if (bmi < 18.5) {
            System.out.println("underweight");
        } else if (bmi < 25) {
            System.out.println("Normal");
        } else if (bmi < 30) {
            System.out.println("overweight");
        } else {
            System.out.println("Obese");
        }
    }


    public static double calculateBMI(double a, double b) {
        return a / (b * b);

    }
}


