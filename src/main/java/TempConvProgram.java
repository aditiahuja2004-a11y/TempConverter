import java.util.Scanner;

public class TempConvProgram {

    private static final String MENU =
            "\nTemperature Converter\n"
                    + "1. Celsius to Fahrenheit\n"
                    + "2. Fahrenheit to Celsius\n"
                    + "3. Celsius to Kelvin\n"
                    + "4. Exit\n"
                    + "Enter your choice (1-4): ";
    private static final String TEMPERATURE_PROMPT = "Enter the temperature: ";
    private static final String INVALID_CHOICE_MESSAGE =
            "Invalid choice. Please enter a number between 1 and 4.";
    private static final String NOT_A_NUMBER_MESSAGE =
            "That is not a number. Please try again.";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            int userChoice = readMenuChoice(scanner);
            switch (userChoice) {
                case 1 -> {
                    double celsius = readTemperature(scanner);
                    double fahrenheit = TemperatureConverter.convertCelsiusToFahrenheit(celsius);
                    System.out.printf("%.2f °C = %.2f °F%n", celsius, fahrenheit);
                }
                case 2 -> {
                    double fahrenheit = readTemperature(scanner);
                    double celsius = TemperatureConverter.convertFahrenheitToCelsius(fahrenheit);
                    System.out.printf("%.2f °F = %.2f °C%n", fahrenheit, celsius);
                }
                case 3 -> {
                    double celsius = readTemperature(scanner);
                    double kelvin = TemperatureConverter.convertCelsiusToKelvin(celsius);
                    System.out.printf("%.2f °C = %.2f K%n", celsius, kelvin);
                }
                case 4 -> running = false;
                default -> System.out.println(INVALID_CHOICE_MESSAGE);
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    // Re-prompts until the user types a whole number, so a typo cannot crash the program.
    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print(MENU);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            scanner.next();
            System.out.println(NOT_A_NUMBER_MESSAGE);
        }
    }

    // Re-prompts until the user types a number; negative temperatures are valid input.
    private static double readTemperature(Scanner scanner) {
        while (true) {
            System.out.print(TEMPERATURE_PROMPT);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            }
            scanner.next();
            System.out.println(NOT_A_NUMBER_MESSAGE);
        }
    }
}
