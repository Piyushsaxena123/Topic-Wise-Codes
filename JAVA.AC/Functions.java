import java.util.Scanner;

public class Functions {

public static void HellowWorld(){
    System.out.println("Hellow world");
    System.out.println("Hellow world");
    System.out.println("Hellow world");
}

// Without useing Parameters
public static void CalculateSum(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value = ");
    int a = sc.nextInt();
    System.out.print("Enter the value = ");
    int b = sc.nextInt();
    sc.close();
    int sum = a + b;
    System.out.println("Sum is : " + sum);

}

// With Parameters ==>>
public static void CalculateSum1(int num1 , int num2) {
    int sum = num1 + num2;
    System.out.println("Sum is : " + sum);
}

// With Return Statement ==>>
public static int CalculateSum2(int num1,int num2) {
int sum = num1 + num2;
return sum;
    
}

public static void main(String[] args) {
    // HellowWorld();
    // CalculateSum();
    
    // // With Parameters ==>>
    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter the value = ");
    // int a = sc.nextInt();
    // System.out.print("Enter the value = ");
    // int b = sc.nextInt();
    // sc.close();
    // CalculateSum1(a, b);


    // With Return Statement ==>>
     Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value = ");
    int a = sc.nextInt();
    System.out.print("Enter the value = ");
    int b = sc.nextInt();
    sc.close();
    int sum = CalculateSum2(a, b);
    System.out.println("Sum is : " + sum);

}
}
