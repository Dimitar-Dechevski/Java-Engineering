import java.util.Scanner;

public class HousePainting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double houseHeight = Double.parseDouble(scanner.nextLine());
        double sideWallLength = Double.parseDouble(scanner.nextLine());
        double roofTriangleHeight = Double.parseDouble(scanner.nextLine());

        double sideWallArea = houseHeight * sideWallLength;
        double windowArea = 1.5 * 1.5;
        double frontAndBackWallArea = 2 * (houseHeight * houseHeight);
        double doorArea = 1.2 * 2;

        double totalWallArea = (2 * sideWallArea)
                - (2 * windowArea)
                + frontAndBackWallArea
                - doorArea;

        double greenPaint = totalWallArea / 3.4;

        double roofRectangleArea = 2 * (houseHeight * sideWallLength);
        double roofTriangleArea = 2 * (houseHeight * roofTriangleHeight / 2);
        double totalRoofArea = roofRectangleArea + roofTriangleArea;

        double redPaint = totalRoofArea / 4.3;

        System.out.printf("%.2f%n", greenPaint);
        System.out.printf("%.2f", redPaint);
    }
}
