import java.util.Scanner;

public class Number100To200 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());
        String output;

        if (number < 100) {
            output = "Less than 100";
        } else if (number >= 100 && number <= 200) {
            output = "Between 100 and 200";
        } else {
            output = "Greater than 200";
        }

        System.out.println(output);

    }
}
