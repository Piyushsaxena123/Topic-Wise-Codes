class leetcode73 {
    public static void markRow(int[][] matrix1) {
        int m = matrix1.length; // row
        int n = matrix1[0].length; // column
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix1[i][j] == 0) {
                    // Row
                    for (int k = 0; k < m; k++) {
                        if (matrix1[i][k] != 0) {
                            matrix1[i][k] = -1;
                        }
                    }
                    // column
                    for (int k = 0; k < n; k++) {
                        if (matrix1[k][j] != 0) {
                            matrix1[k][j] = -1;
                        }
                    }

                }
            }

        }
        // Replace -1 to 0
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix1[i][j] == -1) {
                    matrix1[i][j] = 0;
                }
            }

        }
    }

    public static void main(String[] args) {
        int matrix1[][] = {
                { 1, 1, 1, 1 },
                { 1, 0, 0, 1 },
                { 1, 1, 0, 1 },
                { 1, 1, 1, 1 } };
        markRow(matrix1);
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }

    }
}