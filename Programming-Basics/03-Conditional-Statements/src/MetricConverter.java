import java.util.Scanner;

public class MetricConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double number = Double.parseDouble(scanner.nextLine());
        String input = scanner.nextLine();
        String output = scanner.nextLine();

        double result;

        if (input.equals("mm") && output.equals("cm")) {
            result = number / 10;
        } else if (input.equals("mm") && output.equals("m")) {
            result = number / 1000;
        } else if (input.equals("cm") && output.equals("mm")) {
            result = number * 10;
        } else if (input.equals("cm") && output.equals("m")) {
            result = number / 100;
        } else if (input.equals("m") && output.equals("cm")) {
            result = number * 100;
        } else {
            result = number * 1000;
        }

        System.out.printf("%.3f", result);
    }
}
