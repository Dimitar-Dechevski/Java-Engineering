import java.util.Scanner;

public class TimePlus15Minutes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int hours = Integer.parseInt(scanner.nextLine());
        int minutes = Integer.parseInt(scanner.nextLine());

        if (hours == 23 && minutes >= 45 && minutes <= 59) {
            hours = 0;
            minutes = minutes + 15 - 60;
        } else if (hours != 23 && minutes >= 45 && minutes <= 59) {
            hours = hours + 1;
            minutes = minutes + 15 - 60;
        } else {
            minutes = minutes + 15;
        }

        if (minutes < 10) {
            System.out.printf("%d:0%d", hours, minutes);
        } else {
            System.out.printf("%d:%d", hours, minutes);
        }
    }
}
