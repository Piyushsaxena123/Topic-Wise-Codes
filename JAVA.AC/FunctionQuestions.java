public class FunctionQuestions {

    // // Q 1. ==>> Product of two numbers ==>>
    // public static int product(int a, int b) {
    //     int product = a * b;
    //     return product;
        
    // }
    // public static void main(String[] args) {
    //    Scanner sc = new Scanner(System.in);
    //    System.out.print("Enter the value of a = ");
    //     int a = sc.nextInt();
    //     System.out.print("Enter the value of b = ");
    //     int b = sc.nextInt();
    //     sc.close();
    //     int prod = product(a, b);
    //     System.out.println("Product of two number = " + prod);
// }


//  // Q 2. ==>> Factorial of  numbers ==>>
// public static int factorial(int n){
//     int f = 1;
//     for(int i = 1; i<=n ; i++){
//         f = f * i;
//     }
//      return f;
// }
// public static void main(String[] args) {
//     System.out.println("Factorial of n = " + factorial(4));
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter the value of n = ");
//     int n = sc.nextInt();
//     sc.close();
//     System.out.println("Factorial of n = " + factorial(n));
// }

 

// // Q 3. ==>> Binomial coefficient {nCr = n! / r!*(n-r)!} ==>>

// Function for Fcatorial ==>>
    // Function for Factorial
    public static int fact(int i) {
        int fac = 1;
        for (int m = 1; m <= i; m++) {
            fac = fac * m;
        }
        return fac;
    }

    // Function for Binomial Coefficient
    public static int Binomial(int n, int r) {
        int n_fact = fact(n);
        int r_fact = fact(r);
        int nmr_fact = fact(n - r);

        int Binomial_coeff = n_fact / (r_fact * nmr_fact);
        return Binomial_coeff;
    }

    public static void main(String[] args) {
        int n = 7;
        int r = 6;
        System.out.print("Binomial of n and r = " + Binomial(n, r));  // Should print 7
    }
}

