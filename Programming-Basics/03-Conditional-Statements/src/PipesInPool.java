import java.util.Scanner;

public class PipesInPool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int poolCapacity = Integer.parseInt(scanner.nextLine());
        int firstPipeFlowRate = Integer.parseInt(scanner.nextLine());
        int secondPipeFlowRate = Integer.parseInt(scanner.nextLine());
        double hours = Double.parseDouble(scanner.nextLine());

        double firstPipeVolume = firstPipeFlowRate * hours;
        double secondPipeVolume = secondPipeFlowRate * hours;
        double totalWaterVolume = firstPipeVolume + secondPipeVolume;

        if (totalWaterVolume > poolCapacity) {
            System.out.printf("For %.2f hours the pool overflows with %.2f liters.", hours, totalWaterVolume - poolCapacity);
        } else {
            double poolFillPercentage = totalWaterVolume / poolCapacity * 100;
            double firstPipePercentage = firstPipeVolume / totalWaterVolume * 100;
            double secondPipePercentage = secondPipeVolume / totalWaterVolume * 100;
            System.out.printf("The pool is %.2f%% full. Pipe 1: %.2f%%. Pipe 2: %.2f%%.", poolFillPercentage, firstPipePercentage, secondPipePercentage);
        }
    }
}
