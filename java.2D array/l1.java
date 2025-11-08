import java.util.Scanner;
public class l1 {
    
    public static boolean findLargestNumber(int[][] matrix) {
        int max = Integer.MIN_VALUE;
        int rowIndex = -1;
        int colIndex = -1;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                    rowIndex = i;
                    colIndex = j;
                }
            }
        }

        if (rowIndex != -1 && colIndex != -1) {
            System.out.println("The Largest Element is " + max + " found at index = (" + rowIndex + "," + colIndex + ")");
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = new int[3][3];
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 9 integers for the 3x3 matrix : ");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        findLargestNumber(matrix);
        sc.close();
    }
}


