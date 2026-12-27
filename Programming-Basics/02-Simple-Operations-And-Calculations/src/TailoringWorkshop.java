import java.util.Scanner;

public class TailoringWorkshop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int tables = Integer.parseInt(scanner.nextLine());
        double length = Double.parseDouble(scanner.nextLine());
        double width = Double.parseDouble(scanner.nextLine());

        double rectangleCover = tables * (length + 2 * 0.30) * (width + 2 * 0.30);
        double squareCover = tables * (length / 2) * (length / 2);

        double resultDollars = rectangleCover * 7 + squareCover * 9;
        double resultLev = resultDollars * 1.85;

        System.out.printf("%.2f USD%n", resultDollars);
        System.out.printf("%.2f BGN", resultLev);

    }
}
