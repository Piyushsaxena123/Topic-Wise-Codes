// import java.util.*;

import java.util.Scanner;

public class Ifelseinjava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age = ");
        int a = sc.nextInt();
        if(a>=18){
            System.out.println("Adult, You are elegible for vote as well as Driving");
        }
        if(a >13 && a < 18){
            System.out.println("Teenager, But you are Not elegible for vote as well as Driving");
        }
        else{
            System.out.println("Not Adult, You are Not elegible for vote as well as Driving");
        }
        sc.close();
    }
}
