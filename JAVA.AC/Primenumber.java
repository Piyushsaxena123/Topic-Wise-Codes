import java.util.Scanner;
public class Primenumber {
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter the number = ");
    //     int n = sc.nextInt();
    //     if(n == 2){
    //     System.out.println("n is Prime");
    //     }
    //    else{
    //      boolean isPrime = true;
    //     for (int i = 2; i <= n-1; i++){
    //     if(n % i == 0){ // 12 % 2 == 0 , n is a multiple of i (i not equal to 1 or n)
    //         isPrime = false; //  Not true
    //     }
    //     }
    //     if(isPrime == true){ // 2 % 2 == 0 , ture == true , n is prime
    //         System.out.println("n is Prime");
    //     }
    //     else{
    //         System.out.println("n is not Prime"); // true == false , n is not Prime
    //     }
    // sc.close();
    // }
    //   }







    // // OPTIMISED CODE ==>>
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value = ");
        int n = sc.nextInt();
        if(n == 2){
            System.out.println("n is Prime");
        }
        
        boolean isPrime = true;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                isPrime = false; 
            //  true = false , Not Prime
            //  true = true , Prime
            }
        }
        if(isPrime = true){
            System.out.println("n is a Prime number");
        }
        else{
            System.out.println("n is not a Prime number");
        }
    sc.close();
    }
}
 
