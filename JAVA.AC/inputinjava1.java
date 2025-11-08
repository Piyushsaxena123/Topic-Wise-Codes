import java.util.Scanner;

public class inputinjava1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Use sc.next() for a single word or token
        System.out.print("Enter a single word: ");
        String input = sc.next();
        System.out.println("You entered: " + input);

        // Consume the newline character left by sc.next()
        sc.nextLine();

        // Use sc.nextLine() for a full line of text
        System.out.print("Enter a full line of text: ");
        String name = sc.nextLine();
        System.out.println("You entered: " + name);

        // Use sc.nextInt() to read an integer
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();
        System.out.println("You entered: " + number);

        // Use sc.nextFloat() to read a floating-point number
        System.out.print("Enter a floating-point number: ");
        float price = sc.nextFloat();
        System.out.println("You entered: " + price);

        // Close the scanner to release resources
        sc.close();
    }
}
