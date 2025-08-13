package DATASTR;

public class rotateImage {
    public static void rotate(int[][] matrix ){
        int n= matrix.length;
        for(int layer = 0; layer < n/2 ; ++layer){
            int first = layer ; 
            int last = n-1-layer;
            for(int i = first; i < last; ++i){
                int offset = i - first;
                int top = matrix[first][i]; //save top

                //left->top
                matrix[first][i] = matrix[last][last-offset];
                
                //bottom -> last
                matrix[last-offset][first] = matrix[i][last];
                
                //right -> bottom
                matrix[last][last - offset] = matrix[i][last];

                //top - > right
                matrix[i][last]= top;


            }
        }
    }

    public static void printMatrix(int[][] matrix){
        for(int i=0 ; i< matrix.length; i++){
            for(int j =0 ; j<matrix[0].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] mat = {{1,2,3},
                        {4,5,6},
                        {7,8,9}};
        System.out.println("Original matrix:");
        printMatrix(mat);

        System.out.println("Rotated matrix :");
        rotate(mat);

        printMatrix(mat);
    }
}
