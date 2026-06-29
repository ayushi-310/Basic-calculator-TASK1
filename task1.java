import java.util.Scanner;

public class task1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter 2nd number: ");
        int num2 = sc.nextInt();

        sc.close();
        Calculator c = new Calculator();
        System.out.println("Addition: " + c.add(num1, num2));
        System.out.println("Subtraction: " + c.subtract(num1, num2));
        System.out.println("Multiplication: " + c.multiply(num1, num2));
        System.out.println("Division: " + c.divide(num1, num2));
    }

}
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}
