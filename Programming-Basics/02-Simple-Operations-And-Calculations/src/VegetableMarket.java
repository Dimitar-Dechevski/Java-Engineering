import java.util.Scanner;

public class VegetableMarket {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double priceVegetable = Double.parseDouble(scanner.nextLine());
        double priceFruit = Double.parseDouble(scanner.nextLine());
        int vegetable = Integer.parseInt(scanner.nextLine());
        int fruit = Integer.parseInt(scanner.nextLine());

        double resultInEuros = ((priceVegetable * vegetable) + (fruit * priceFruit)) / 1.94;
        System.out.printf("%.2f", resultInEuros);

    }
}
