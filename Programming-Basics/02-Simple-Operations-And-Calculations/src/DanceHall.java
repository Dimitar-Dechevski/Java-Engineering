import java.util.Scanner;

public class DanceHall {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double lengthInMeters = Double.parseDouble(scanner.nextLine());
        double widthInMeters = Double.parseDouble(scanner.nextLine());
        double wardrobeSideInMeters = Double.parseDouble(scanner.nextLine());

        double areaInCentimeters = (lengthInMeters * 100) * (widthInMeters * 100);
        double wardrobeAreaInCentimeters = (wardrobeSideInMeters * 100) * (wardrobeSideInMeters * 100);
        double benchAreaInCentimeters = areaInCentimeters / 10;
        double freeSpace = areaInCentimeters - wardrobeAreaInCentimeters - benchAreaInCentimeters;
        double countOfDancers = freeSpace / (40 + 7000);

        System.out.printf("%.0f", Math.floor(countOfDancers));
    }
}
