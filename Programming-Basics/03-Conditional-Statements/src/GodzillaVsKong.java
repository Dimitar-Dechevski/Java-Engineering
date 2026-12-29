import java.util.Scanner;

public class GodzillaVsKong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double budget = Double.parseDouble(scanner.nextLine());
        int persons = Integer.parseInt(scanner.nextLine());
        double clothingPrice = Double.parseDouble(scanner.nextLine());

        double decorAmount = budget * 10 / 100;
        double clothingAmount = clothingPrice * persons;
        double cost = decorAmount + clothingAmount;

        if (persons > 150) {
            cost = cost - clothingAmount * 10 / 100;
        }

        if (budget >= cost) {
            System.out.println("Action!");
            System.out.printf("Wingard starts filming with %.2f leva left.", budget - cost);
        } else {
            System.out.println("Not enough money!");
            System.out.printf("Wingard needs %.2f leva more.", cost - budget);
        }

    }
}
