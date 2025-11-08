public class SpiralMatrix {
    public static void Spiralmatrix(int matrix[][]){
        int startRow = 0;
        int startColumn = 0;
        int EndRow = matrix.length - 1;
        int EndColumn = matrix[0].length - 1;

        while (startRow<=EndRow && startColumn<=EndColumn) {
            // Top ==>>
            for(int j = startRow; j<=EndColumn;j++){
                System.out.print(matrix[startRow][j] + " ");
            }
            // Right ==>>
            for(int i = startRow+1;i<=EndRow;i++){
                System.out.print(matrix[i][EndColumn] + " ");
            }
            // Bottom ==>>
            for(int j = EndColumn - 1; j>=startColumn; j--){
               if(startRow == EndRow){
                break;
               }
                System.out.print(matrix[EndRow][j] + " ");
            }
            // Left ==>>
            for(int i = EndRow - 1; i>=startRow +  1; i--){
                if(startColumn == EndColumn){
                    break;
                }
                System.out.print(matrix[i][startColumn] + " ");
            }
            startRow++;
            startColumn++;
            EndRow--;
            EndColumn--;
            
           
        }
    }
    public static void main(String[] args) {
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
                       Spiralmatrix(matrix);
    }
}
