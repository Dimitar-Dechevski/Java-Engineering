import java.util.Scanner;

public class Fishland {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double mackerelPrice = Double.parseDouble(scanner.nextLine());
        double spratPrice = Double.parseDouble(scanner.nextLine());
        double bonitoKilograms = Double.parseDouble(scanner.nextLine());
        double horseMackerelKilograms = Double.parseDouble(scanner.nextLine());
        double musselsKilograms = Double.parseDouble(scanner.nextLine());

        double bonitoPrice = mackerelPrice + mackerelPrice * 60 / 100;
        double horseMackerelPrice = spratPrice + spratPrice * 80 / 100;
        double musselsPrice = 7.50;

        double result = bonitoPrice * bonitoKilograms + horseMackerelPrice * horseMackerelKilograms + musselsPrice * musselsKilograms;
        System.out.printf("%.2f", result);

    }
}
