import java.util.Scanner;

public class productinjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt the user for the first integer
        System.out.print("Enter the first integer: ");
        int a = sc.nextInt();

        // Prompt the user for the second integer
        System.out.print("Enter the second integer: ");
        int b = sc.nextInt();

        // Calculate the product
        int product = a * b;

        // Display the result
        System.out.println("The product of " + a + " and " + b + " is: " + product);

        // Close the Scanner
        sc.close();
    }
}
