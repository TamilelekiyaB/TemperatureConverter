import java.util.Scanner;

public class TemperatureConverter {
    static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- Temperature Converter -----");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose an option (1 or 2): ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature value: ");
        double temp = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.printf("Converted Temperature: %.2f degree F\n",
                        celsiusToFahrenheit(temp));
                break;

            case 2:
                System.out.printf("Converted Temperature: %.2f degree C\n",
                        fahrenheitToCelsius(temp));
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
