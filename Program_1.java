import java.util.Scanner;

class Calculator {

    // Method to perform calculation
    public double calculate(double a, double b, String operation) {

        switch (operation.toLowerCase()) {

            case "add":
                return a + b;

            case "subtract":
                return a - b;

            case "multiply":
                return a * b;

            case "divide":
                if (b != 0) {
                    return a / b;
                } else {
                    System.out.println("Error: Division by zero");
                    return 0;
                }

            default:
                System.out.println("Invalid operation");
                return 0;
        }
    }
}

public class Program_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        sc.nextLine(); // clear buffer

        System.out.print("Enter operation (add / subtract / multiply / divide): ");
        String operation = sc.nextLine();

        Calculator calculator = new Calculator();
        double result = calculator.calculate(a, b, operation);

        System.out.println("Result = " + result);
    }
}