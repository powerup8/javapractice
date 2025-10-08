package level1;
import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        int temp = input.nextInt();

        System.out.print("Enter the unit : ");
        char unit = input.next().charAt(0);  

        if (unit == 'C' || unit == 'c') {
            double fahrenheit = (temp * 9.0 / 5) + 32;
            System.out.println("Temperature in Fahrenheit: " + fahrenheit);
        } else if (unit == 'F' || unit == 'f') {
            double celsius = (temp - 32) * 5.0 / 9;
            System.out.println("Temperature in Celsius: " + celsius);
        } else {
            System.out.println("Invalid unit. Please enter C or F.");
        }

        input.close();
    }
}

