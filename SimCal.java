
import java.util.Scanner;

class SimCal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        System.out.println("Simple Calculator will be active:");
        System.out.println("1:Addition");
        System.out.println("2:Subtraction");
        System.out.println("3:Multiplication");
        System.out.println("4:Division");
        System.out.print("Choose an operation (1-4): ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 -> System.out.println("Addition: " + (num1 + num2));
            case 2 -> System.out.println("Subtraction: " + (num1 - num2));
            case 3 -> System.out.println("Multiplication: " + (num1 * num2));
            case 4 -> System.out.println("Division: " + (num1 / num2));
            default -> System.out.println("Invalid choice");
        }
    }
}