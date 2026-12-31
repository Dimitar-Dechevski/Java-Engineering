import java.util.Scanner;

public class FuelTankPart2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String fuelType = scanner.nextLine();
        double fuelQuantityInLiters = Double.parseDouble(scanner.nextLine());
        String hasClubCard = scanner.nextLine();
        double totalFuelCost;

        if (fuelType.equals("Gas")) {
            totalFuelCost = fuelQuantityInLiters * 0.93;
            if (hasClubCard.equals("Yes")) {
                totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.08);
            }

            if (fuelQuantityInLiters >= 20 && fuelQuantityInLiters <= 25) {
                totalFuelCost -= totalFuelCost * 8 / 100;
            } else if (fuelQuantityInLiters > 25) {
                totalFuelCost -= totalFuelCost * 10 / 100;
            }
        } else if (fuelType.equals("Diesel")) {
            totalFuelCost = fuelQuantityInLiters * 2.33;
            if (hasClubCard.equals("Yes")) {
                totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.12);
            }

            if (fuelQuantityInLiters >= 20 && fuelQuantityInLiters <= 25) {
                totalFuelCost -= totalFuelCost * 8 / 100;
            } else if (fuelQuantityInLiters > 25) {
                totalFuelCost -= totalFuelCost * 10 / 100;
            }
        } else {
            totalFuelCost = fuelQuantityInLiters * 2.22;
            if (hasClubCard.equals("Yes")) {
                totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.18);
            }

            if (fuelQuantityInLiters >= 20 && fuelQuantityInLiters <= 25) {
                totalFuelCost -= totalFuelCost * 8 / 100;
            } else if (fuelQuantityInLiters > 25) {
                totalFuelCost -= totalFuelCost * 10 / 100;
            }
        }

        System.out.printf("%.2f lv.", totalFuelCost);
    }
}
