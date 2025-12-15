import java.util.Scanner;
public class TemperatureConverter {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
int choice;
double temp, converted;
System.out.println("==== Temperature Converter ====");
System.out.println("1. Celsius to Fahrenheit");
System.out.println("2. Celsius to Kelvin");
System.out.println("3. Fahrenheit to Celsius");
System.out.println("4. Kelvin to Celsius");
System.out.println("5. Fahrenheit to Kelvin");
System.out.println("6. Kelvin to Fahrenheit");
System.out.print("Enter your choice (1-6): ");
choice = input.nextInt();
switch (choice) {
case 1:
System.out.print("Enter temperature in Celsius: ");
temp = input.nextDouble();
converted = (temp * 9 / 5) + 32;
System.out.printf("Temperature in Fahrenheit: %.2f°F%n", converted);
break;
case 2:
System.out.print("Enter temperature in Celsius: ");
temp = input.nextDouble();
converted = temp + 273.15;
System.out.printf("Temperature in Kelvin: %.2fK%n", converted);
break;
case 3:
System.out.print("Enter temperature in Fahrenheit: ");
temp = input.nextDouble();
converted = (temp - 32) * 5 / 9;
System.out.printf("Temperature in Celsius: %.2f°C%n", converted);
break;
case 4:
System.out.print("Enter temperature in Kelvin: ");
temp = input.nextDouble();
converted = temp - 273.15;
System.out.printf("Temperature in Celsius: %.2f°C%n", converted);
break;
case 5:
System.out.print("Enter temperature in Fahrenheit: ");
temp = input.nextDouble();
converted = (temp - 32) * 5 / 9 + 273.15;
System.out.printf("Temperature in Kelvin: %.2fK%n", converted);
break;
case 6:
System.out.print("Enter temperature in Kelvin: ");
temp = input.nextDouble();
converted = (temp - 273.15) * 9 / 5 + 32;
System.out.printf("Temperature in Fahrenheit: %.2f°F%n", converted);
break;
default:
System.out.println("Invalid choice! Please select between 1-6.");
}
input.close();
}
}


