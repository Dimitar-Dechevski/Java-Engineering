import java.util.Scanner;

public class Number1To9ToText {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());
        String output;

        if (number == 1) {
            output = "one";
        } else if (number == 2) {
            output = "two";
        } else if (number == 3) {
            output = "three";
        } else if (number == 4) {
            output = "four";
        } else if (number == 5) {
            output = "five";
        } else if (number == 6) {
            output = "six";
        } else if (number == 7) {
            output = "seven";
        } else if (number == 8) {
            output = "eight";
        } else if (number == 9) {
            output = "nine";
        } else {
            output = "number too big";
        }

        System.out.println(output);

    }
}
