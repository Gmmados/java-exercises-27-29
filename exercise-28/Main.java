import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double total = 0.0;
        double price;

        try (Scanner input = new Scanner(System.in)) {
            do {
                System.out.print("Enter an item price (-1 to finish): ");
                price = input.nextDouble();

                if (price != -1) {
                    total += price;
                }
            } while (price != -1);
        }

        System.out.printf("Total price = %.2f%n", total);
    }
}
