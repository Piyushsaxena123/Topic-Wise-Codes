public class Prime_Using_Function {
    // public static boolean prime_number(int n) {
    //     if(n == 2){
    //         return true;
    //     }
        
    //     // boolean isPrime = true;
    //     for(int i = 2; i<= n-1 ; i++){
    //         if(n % i == 0){
    //             // isPrime = false;
    //             // break;
    //             return false;
    //         }
    //     }
    //     return true;
    // }
    
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     sc.close();
    //     System.out.println(prime_number(n));

    // }




    // Optimized code for Prime by using root of n ==>>
    public static boolean isPrime(int n) {
        if(n == 2){
            return true;
        }
        for(int j = 2; j<=Math.sqrt(n);j++){
            if(n % j == 0){
                return false;
            }
        } return true;
    } 
    public static void main(String[] args) {
        System.out.println(isPrime(4));
    }
}
