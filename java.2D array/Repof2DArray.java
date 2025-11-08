import java.util.Scanner;
class Repof2DArray{
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        int n = matrix.length; // 3(Row)
        int m = matrix[0].length; // 3(Column)

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array you want to right = ");
       
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        // Output ==>>
        // System.out.print("[");
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                System.out.print( matrix[i][j] + " ");
            }System.out.println();
        }
        // System.out.print("]");
        sc.close();
    }
}