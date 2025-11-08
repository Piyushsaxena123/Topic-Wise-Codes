public class leetcode59 {
    public static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int StartRow = 0;
        int StartCol = 0;
        int EndRow = n - 1;
        int EndCol = n - 1;
        int num = 1;

        while (StartRow <= EndRow && StartCol <= EndCol) {
            // Top
            for (int j = StartCol; j <= EndCol; j++) {
                matrix[StartRow][j] = num++;
            }
            // Right
            for (int i = StartRow + 1; i <= EndRow; i++) {
                matrix[i][EndCol] = num++;
            }
            // Bottom
            if (StartRow < EndRow) {
                for (int j = EndCol - 1; j >= StartCol; j--) {
                    matrix[EndRow][j] = num++;
                }
            }
            // Left
            if (StartCol < EndCol) {
                for (int i = EndRow - 1; i > StartRow; i--) {
                    matrix[i][StartCol] = num++;
                }
            }

            StartRow++;
            StartCol++;
            EndRow--;
            EndCol--;
        }
        return matrix;
    }

    public static void main(String[] args) {
        int n = 3;
        int[][] result = generateMatrix(n);

        for (int[] row : result) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }
}
