import java.util.Scanner;
public class CharacterPatternABC {
        public static void main(String[] args) {
            Scanner sc  = new Scanner(System.in);
            System.out.print("Enter the value = ");
            int n = sc.nextInt();
            sc.close();
            char chars = 'A';
            for(int i = 1; i<=n;i++){
              for(int j =1 ; j<=i; j++){
                System.out.print(chars);
                chars++;
              }System.out.println();
            }
        }
}
