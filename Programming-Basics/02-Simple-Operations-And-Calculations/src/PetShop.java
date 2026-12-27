import java.util.Scanner;

public class PetShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int dogs = Integer.parseInt(scanner.nextLine());
        int otherAnimals = Integer.parseInt(scanner.nextLine());

        double result = dogs * 2.50 + otherAnimals * 4.0;

        System.out.printf("%.2f lv.", result);
    }
}
