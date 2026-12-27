import java.util.Scanner;

public class TwoDRectangleArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double x1 = Double.parseDouble(scanner.nextLine());
        double y1 = Double.parseDouble(scanner.nextLine());
        double x2 = Double.parseDouble(scanner.nextLine());
        double y2 = Double.parseDouble(scanner.nextLine());

        double length =  Math.abs(x2 - x1);
        double width = Math.abs(y2 - y1);
        double area = length * width;
        double perimeter = 2 * (length + width);

        System.out.printf("%.2f%n", area);
        System.out.printf("%.2f", perimeter);
    }
}
