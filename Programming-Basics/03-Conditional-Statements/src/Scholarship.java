import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double income = Double.parseDouble(scanner.nextLine());
        double averageGrade = Double.parseDouble(scanner.nextLine());
        double minimumSalary = Double.parseDouble(scanner.nextLine());

        if (income < minimumSalary & averageGrade > 4.50 && averageGrade < 5.50) {
            double scholarship = minimumSalary * 35 / 100;
            System.out.printf("You get a Social scholarship %.0f BGN", Math.floor(scholarship));
        } else if (income < minimumSalary && averageGrade >= 5.50) {
            double socialScholarship = minimumSalary * 35 / 100;
            double scholarship = averageGrade * 25;
            if (socialScholarship > scholarship) {
                System.out.printf("You get a Social scholarship %.0f BGN", Math.floor(socialScholarship));
            } else {
                System.out.printf("You get a scholarship for excellent results %.0f BGN", Math.floor(scholarship));
            }
        } else if (income >= minimumSalary && averageGrade >= 5.50) {
            double scholarship = averageGrade * 25;
            System.out.printf("You get a scholarship for excellent results %.0f BGN", Math.floor(scholarship));
        } else {
            System.out.println("You cannot get a scholarship!");
        }

    }
}
