import java.util.Scanner;
public class HalfPyramidorNumberTringle {
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter the value = ");
    //     int n = sc.nextInt();
    //     sc.close();
    //     int m = 0;
    //     for(int l = 1 ; l<=n ;l++){
    //         for(int s = 1 ; s<=l ; s++){
    //            System.out.print(m + s);
    //         }System.out.println();
    //     }
    // }

    
    
    
    // Optimised Approch ==>>

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value = ");
        int n = sc.nextInt();
        sc.close();
        for(int i = 1; i<=n; i++){
            for(int m = 1; m<=i ; m++){
                  System.out.print(m);
            }System.out.println();
        }
    }
}
