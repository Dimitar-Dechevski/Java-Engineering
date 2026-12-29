import java.util.Scanner;

public class BonusScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double points = Integer.parseInt(scanner.nextLine());
        double bonus = 0.00;

        if (points <= 100) {
            bonus += 5;
        } else if (points > 100 && points <= 1000) {
            bonus += points * 20 / 100;
        } else {
            bonus += points * 10 / 100;
        }

        if (points % 10 == 5) {
            bonus += 2;
        } else if (points % 2 == 0) {
            bonus += 1;
        }

        System.out.println(bonus);
        System.out.println(points + bonus);
    }
}
