import java.util.Scanner;

public class TrainingLab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double lengthInMeters = Double.parseDouble(scanner.nextLine());
        double widthInMeters = Double.parseDouble(scanner.nextLine());

        double lengthInCentimeter = lengthInMeters * 100;
        double widthInCentimeter = widthInMeters * 100;

        double workplaceByWidth = Math.floor((widthInCentimeter - 100) / 70);
        double workplaceByLength = Math.floor(lengthInCentimeter / 120);
        double totalWorkplace = (workplaceByLength * workplaceByWidth) - 3;

        System.out.printf("%.0f", totalWorkplace);
    }
}
