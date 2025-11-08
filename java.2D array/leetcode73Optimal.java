public class leetcode73Optimal {
    public static void mark(int matrix1[][]){
        int m = matrix1.length;
        int n = matrix1[0].length;
     int row[] = new  int[m];
     int col[] = new int[n];

     for(int i = 0; i<m; i++){
        for(int j = 0; j <n ; j++){
            if(matrix1[i][j] == 0){
                row[i] = 1;
                col[j] = 1;
            }
        }
     }
      for(int i = 0; i<m; i++){
        for(int j = 0; j <n ; j++){
            if(row[i] == 1 || col[j] == 1){
           matrix1[i] [j] = 0;
        }
        }}

    }
     public static void main(String[] args) {
        int matrix1[][] = {
                { 1, 1, 1, 1 },
                { 1, 0, 1, 1 },
                { 1, 1, 0, 1 },
                { 1, 0, 0, 1 } };
       mark(matrix1);
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }

    }
}
