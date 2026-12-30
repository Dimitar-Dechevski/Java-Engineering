import java.util.Scanner;

public class FuelTankPart2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String fuelType = scanner.nextLine();
        double fuelQuantityInLiters = Double.parseDouble(scanner.nextLine());
        String hasClubCard = scanner.nextLine();
        double totalFuelCost = 0.00;

        switch (fuelType) {
            case "Gas":
                totalFuelCost = fuelQuantityInLiters * 0.93;
                if (hasClubCard.equals("Yes")) {
                    totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.08);
                }
                break;
            case "Diesel":
                totalFuelCost = fuelQuantityInLiters * 2.33;
                if (hasClubCard.equals("Yes")) {
                    totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.12);
                }
                break;
            case "Gasoline":
                totalFuelCost = fuelQuantityInLiters * 2.22;
                if (hasClubCard.equals("Yes")) {
                    totalFuelCost = totalFuelCost - (fuelQuantityInLiters * 0.18);
                }
                break;
        }

        if (fuelQuantityInLiters >= 20 && fuelQuantityInLiters <= 25) {
            totalFuelCost -= totalFuelCost * 8 / 100;
        } else if (fuelQuantityInLiters > 25) {
            totalFuelCost -= totalFuelCost * 10 / 100;
        }

        System.out.printf("%.2f lv.", totalFuelCost);
    }
}
