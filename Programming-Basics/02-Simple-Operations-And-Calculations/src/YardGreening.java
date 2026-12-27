import java.util.Scanner;

public class YardGreening {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double meters = Double.parseDouble(scanner.nextLine());

        double result = meters * 7.61;
        double discount = result * 18 / 100;
        double resultWithDiscount = result - discount;

        System.out.printf("The final price is: %.2f lv.%n", resultWithDiscount);
        System.out.printf("The discount is: %.2f lv.", discount);
    }
}
