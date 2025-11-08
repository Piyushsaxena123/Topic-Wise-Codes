import java.util.Scanner;
public class All_Prime_in_Range {
    // Optimized code for Prime by using root of n ==>>
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if(n == 2){
            return true;
        }
        for(int j = 2; j<=Math.sqrt(n);j++){
            if(n % j == 0){
                return false;
            }
        } return true;
    } 

     
     public static void Primes_In_Range(int n){
         
        System.out.print("Prime number from 2 to " + n + " = " );
        for(int i = 2; i<=n;i++){
            if(isPrime(i)){
                System.out.print(i + " ");
            }
        }
       
     }



    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the number is Prime = ");
       int n = sc.nextInt();
       sc.close();
       System.out.println("Prime = "+ isPrime(n));
       System.out.print("");
       Primes_In_Range(n);
    }
}
