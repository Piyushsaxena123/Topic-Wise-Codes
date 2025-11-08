import java.util.Scanner;

public class quesonIfelseinjava {
    public static void main(String[] args) {
    //  Q1. Which is greater a or b
    // int a = 1;
    // int b = 3;
    // if(a>=b){
    //     System.out.println("a is greater number");
    // }
    // else{
    //     System.out.println("b is greater number");
    // }

    // Q2. Find the number is Odd or even ==>
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter your number Pls = ");
//     int num = sc.nextInt();
//     if(num % 2 == 0){
//         System.out.println("The number you entered is a = EVEN Number");
       
//     }
//     else{
//         System.out.println("The number you entered is a = ODD Number");
//     }
// sc.close();



// Q3. Income Tax Calculator ==>
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter your tax please = ");
// int income = sc.nextInt();
// int tax;
// if(income < 500000){
//    tax = 0;
// }
// else if(income >= 500000 && income<= 1000000){
//     tax = (int)(income * 0.2);
// }
// else{
//     tax = (int)(income * 0.3);
// }
// System.out.println("Your income tax = " + tax);
// sc.close();


 //  Q4. Which is greater a or b or c
// int A = 1;
// int B = 3;
// int C = 6;

// if((A>=B) && (A>=C)){
//     System.out.println("A is Greater");
// }
// else if((B>=A) && (B>=C)){
//     System.out.println("B is Greater");
// }
// else{
//     System.out.println("C is Greater");
// }


// Q5. Check if a student will Pass or Fail by using Ternary Operator ?

Scanner sc = new Scanner(System.in);
System.out.print("Enter yours marks = ");
int marks = sc.nextInt();
String status = (marks >= 33)? "Pass" : "Fail";
System.out.println(status);
sc.close();



    }
}
