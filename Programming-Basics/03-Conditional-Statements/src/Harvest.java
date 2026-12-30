import java.util.Scanner;

public class Harvest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int vineyardArea = Integer.parseInt(scanner.nextLine());
        double grapesPerSquareMeter = Double.parseDouble(scanner.nextLine());
        int requiredWineLiters = Integer.parseInt(scanner.nextLine());
        int workers = Integer.parseInt(scanner.nextLine());

        double totalGrapes = vineyardArea * grapesPerSquareMeter;
        double totalWine = (totalGrapes * 40 / 100) / 2.5;

        if (totalWine >= requiredWineLiters) {
            System.out.printf("Good harvest this year! Total wine: %.0f liters.%n", Math.floor(totalWine));
            System.out.printf("%.0f liters left -> %.0f liters per person.", Math.ceil(totalWine - requiredWineLiters), Math.ceil((totalWine - requiredWineLiters) / workers));
        } else {
            System.out.printf("It will be a tough winter! More %.0f liters wine needed.", Math.floor(requiredWineLiters - totalWine));
        }

    }
}
