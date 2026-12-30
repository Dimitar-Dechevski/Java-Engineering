import java.util.Scanner;

public class SleepyTomCat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int daysOff = Integer.parseInt(scanner.nextLine());
        int workingDays = 365 - daysOff;
        int totalPlayMinutes = daysOff * 127 + workingDays * 63;

        if (totalPlayMinutes > 30000) {
            System.out.println("Tom will run away");
            int excessPlayMinutes = totalPlayMinutes - 30000;
            int hours = excessPlayMinutes / 60;
            int minutes = excessPlayMinutes % 60;
            System.out.printf("%d hours and %d minutes more for play", hours, minutes);
        } else {
            System.out.println("Tom sleeps well");
            int remainingPlayMinutes = 30000 - totalPlayMinutes;
            int hours = remainingPlayMinutes / 60;
            int minutes = remainingPlayMinutes % 60;
            System.out.printf("%d hours and %d minutes less for play", hours, minutes);
        }

    }
}
