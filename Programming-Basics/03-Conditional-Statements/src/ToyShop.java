import java.util.Scanner;

public class ToyShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double vacationCost = Double.parseDouble(scanner.nextLine());
        int puzzles = Integer.parseInt(scanner.nextLine());
        int dolls = Integer.parseInt(scanner.nextLine());
        int teddyBears = Integer.parseInt(scanner.nextLine());
        int minions = Integer.parseInt(scanner.nextLine());
        int littleTrucks = Integer.parseInt(scanner.nextLine());

        double profit = puzzles * 2.60 + dolls * 3.00
                + teddyBears * 4.10 + minions * 8.20
                + littleTrucks * 2.00;

        int toyCount = puzzles + dolls + teddyBears + minions + littleTrucks;

        if (toyCount >= 50) {
            profit = profit - profit * 25 / 100;
        }

        profit = profit - profit * 10 / 100;

        if (profit >= vacationCost) {
            System.out.printf("Yes! %.2f lv left.", profit - vacationCost);
        } else {
            System.out.printf("Not enough money! %.2f lv needed.", vacationCost - profit);
        }
    }
}
