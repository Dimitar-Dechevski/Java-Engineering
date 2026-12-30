import java.util.Scanner;

public class FlowerShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfMagnolias = Integer.parseInt(scanner.nextLine());
        int numberOfHyacinths = Integer.parseInt(scanner.nextLine());
        int numberOfRoses = Integer.parseInt(scanner.nextLine());
        int numberOfCactus = Integer.parseInt(scanner.nextLine());
        double giftPrice = Double.parseDouble(scanner.nextLine());

        double total = numberOfMagnolias * 3.25 + numberOfHyacinths * 4.00 + numberOfRoses * 3.50 + numberOfCactus * 8.00;
        double totalAfterTaxes = total - (total * 5 / 100);

        if (totalAfterTaxes >= giftPrice) {
            System.out.printf("She is left with %.0f leva.", Math.floor(totalAfterTaxes - giftPrice));
        } else {
            System.out.printf("She will have to borrow %.0f leva.", Math.ceil(giftPrice - totalAfterTaxes));
        }
    }
}
