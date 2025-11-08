import java.util.Scanner;
public class Elseifinjava {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age = ");
        int a = sc.nextInt();
        if(a>=18){
            System.out.println("Adult");
        }
        else if(a >13 && a < 18){
            System.out.println("Teenager");
        }
        else{
            System.out.println("Child");
        }
        sc.close();
    }
}
