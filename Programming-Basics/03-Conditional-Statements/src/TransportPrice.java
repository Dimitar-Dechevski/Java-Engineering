import java.util.Scanner;

public class TransportPrice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int kilometers = Integer.parseInt(scanner.nextLine());
        String timeOfDay = scanner.nextLine();
        double minimumFare;
        double taxiDayFare = 0.70 + kilometers * 0.79;
        double taxiNightFare = 0.70 + kilometers * 0.90;
        double busFare = 0.09 * kilometers;
        double trainFare = 0.06 * kilometers;
        double taxiFare;

        if (timeOfDay.equals("day")) {
            taxiFare = taxiDayFare;
        } else {
            taxiFare = taxiNightFare;
        }

        if (kilometers >= 20 && kilometers < 100) {
            if (taxiFare > busFare) {
                minimumFare = busFare;
            } else {
                minimumFare = taxiFare;
            }
        } else if (kilometers >= 100) {
            if (taxiFare > busFare && trainFare > busFare) {
                minimumFare = busFare;
            } else if (taxiFare > trainFare && busFare > trainFare) {
                minimumFare = trainFare;
            } else {
                minimumFare = taxiFare;
            }
        } else {
            minimumFare = taxiFare;
        }

        System.out.printf("%.2f", minimumFare);
    }
}
