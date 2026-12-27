import java.util.Scanner;

public class AlcoholMarket {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

       double whiskeyPrice = Double.parseDouble(scanner.nextLine());
       double beerLiters = Double.parseDouble(scanner.nextLine());
       double wineLiters = Double.parseDouble(scanner.nextLine());
       double rakiaLiters = Double.parseDouble(scanner.nextLine());
       double whiskeyLiters = Double.parseDouble(scanner.nextLine());

       double rakiaPrice = whiskeyPrice - whiskeyPrice * 50 / 100;
       double winePrice = rakiaPrice - rakiaPrice * 40 / 100;
       double beerPrice = rakiaPrice - rakiaPrice * 80 / 100;

       double result = beerLiters * beerPrice + wineLiters * winePrice + rakiaLiters * rakiaPrice + whiskeyLiters * whiskeyPrice;
       System.out.printf("%.2f", result);

    }
}
