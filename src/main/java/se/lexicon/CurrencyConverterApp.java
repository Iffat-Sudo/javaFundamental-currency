package se.lexicon;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CurrencyConverterApp {
    public static void displayMenu() {
        System.out.println("Currency Converter App:");
        System.out.println("1. Convert SEK to USD");
        System.out.println("2. Convert USD to SEK");
        System.out.println("3. Convert SEK to Euro");
        System.out.println("4. Convert Euro to SEK");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
    public static void showFormattedResult(double amount, String from, double result, String to) {
       LocalDateTime now = LocalDateTime.now();
       DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println(amount + " " + from + " = " + String.format("%.2f", result) + " " + to);
        System.out.println("(Converted on: " + dtf.format(now) + ")");
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = sc.nextInt();

            if (choice==5) {
                System.out.println("Thank you for using our Currency Converter");
                break;
            }
            System.out.println("Enter amount");
            double amount = sc.nextDouble();
            double result;

            switch (choice) {
                case 1:
                    result = ExchangeOperations.convertSEKToUSD(amount);
                    showFormattedResult(amount, "SEK", result, "USD");
                    break;

                    case 2:
                        result = ExchangeOperations.convertUSDToSEK(amount);
                        showFormattedResult(amount, "USD", result, "SEK");
                        break;

                        case 3:
                        result = ExchangeOperations.convertEuroToSEK(amount);
                        showFormattedResult(amount, "SEK", result, "EUR");
                        break;

                        case 4:
                        result = ExchangeOperations.convertEuroToSEK(amount);
                        showFormattedResult(amount, "EUR", result, "SEK");
                        break;

                        default:
                            System.out.println("Invalid choice");
            }
        }
        sc.close();

    }
}
