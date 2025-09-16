//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;

public class Diceroller {
    public static void main(String[] args) {
int Die1 = rollDie(6);
int Die2 = rollDie(6);

        System.out.println("First is " + Die1);
        System.out.println("Second is " + Die2);
    }

    public static int rollDie(int faces) {
        Random random = new Random();
        return random.nextInt(faces) + 1;
    }

    }


