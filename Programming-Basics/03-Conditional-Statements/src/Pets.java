import java.util.Scanner;

public class Pets {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfDays = Integer.parseInt(scanner.nextLine());
        int leftoverFood = Integer.parseInt(scanner.nextLine());
        double dogFoodPerDayInKilograms = Double.parseDouble(scanner.nextLine());
        double catFoodPerDayInKilograms = Double.parseDouble(scanner.nextLine());
        double turtleFoodPerDayInGrams = Double.parseDouble(scanner.nextLine());

        double totalFood = dogFoodPerDayInKilograms * numberOfDays + catFoodPerDayInKilograms * numberOfDays + (turtleFoodPerDayInGrams / 1000) * numberOfDays;

        if (totalFood <= leftoverFood) {
            System.out.printf("%.0f kilos of food left.", Math.floor(leftoverFood - totalFood));
        } else {
            System.out.printf("%.0f more kilos of food are needed.", Math.ceil(totalFood - leftoverFood));
        }


    }
}
