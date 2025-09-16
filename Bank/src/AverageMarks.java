import java.util.Scanner;

public class AverageMarks {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter amount of subjects: ");
        int a = scanner.nextInt();

        int[] marks = new int[a];
        for (int i = 0; i < a; i++) {
            System.out.print("Enter marks for each subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }

        double avg = average(marks);
        System.out.println("Average marks: " + avg);

        if (avg >= 50) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }
    }

    // Method to calculate average
    public static double average(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }
}