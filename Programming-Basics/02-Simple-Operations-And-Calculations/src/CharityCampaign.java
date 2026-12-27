import java.util.Scanner;

public class CharityCampaign {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int days = Integer.parseInt(scanner.nextLine());
        int persons = Integer.parseInt(scanner.nextLine());
        int cake = Integer.parseInt(scanner.nextLine());
        int wafer = Integer.parseInt(scanner.nextLine());
        int pancake = Integer.parseInt(scanner.nextLine());

        double cakeResult = cake * 45;
        double waferResult = wafer * 5.80;
        double pancakeResult = pancake * 3.20;

        double result = ((cakeResult + waferResult + pancakeResult) * persons) * days;
        double resultAfterExpense = result - result / 8;

        System.out.printf("%.2f", resultAfterExpense);
    }
}
