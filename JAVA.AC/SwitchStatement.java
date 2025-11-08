import java.util.Scanner;
public class SwitchStatement {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the number = ");
        // int number = sc.nextInt();
        // switch(number){
        //     case 1 : System.out.println("Samosa");
        //     break;
        //     case 2 : System.out.println("Burger");
        //     break;
        //     case 3 : System.out.println("Mango Shake");
        //     break;
        //     default : System.out.println("We wake up");
        // }
        // sc.close();



        // Make your own calculator by using switch statement ==>>

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number A = ");
        int a = sc.nextInt();
        System.out.print("Enter the number B = ");
        int b = sc.nextInt();
        System.out.print("Operation which you want to perform = ");
        int operator = sc.nextInt();
        switch(operator){
            case 1 : System.out.println("ADD = " + (a + b));
            break;
            case 2: System.out.println("SUBTRACT = " + (a - b));
            break;
            case 3 : System.out.println("DIVISION = " + (a / b));
            break;
            case 4 : System.out.println("MULTIPICATION  = " + (a * b));
            break;
            case 5 : System.out.println("MODULUS = " + (a % b));
            break;
        }
        sc.close();
    }
    
}
