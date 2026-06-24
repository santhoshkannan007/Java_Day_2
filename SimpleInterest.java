import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double DEFAULT_RATE = 5.0;

        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter time (years): ");
        double time = sc.nextDouble();

        System.out.print("Enter rate of interest (or 0 to use default): ");
        double rate = sc.nextDouble();

        if (rate == 0) {
            rate = DEFAULT_RATE;
        }

        double si = (principal * rate * time) / 100;

        System.out.println("Interest = " + si);
    }
}
