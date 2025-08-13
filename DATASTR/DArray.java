package DATASTR;
import java.util.*;
public class DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();
        //printing 2d array
        int numbers[][] = new int[rows][cols];
        
        for(int i = 0; i<rows ; i++){
            for(int j = 0; j<cols ; j++){
                numbers[i][j] = sc.nextInt();
                 
            }
        }

        for(int i =0 ; i<rows ; i++){
              for(int j = 0; j<cols ; j++){
                System.out.print(numbers[i][j] +" ");
            }
            System.out.println();
        }
        //finding the no at index
        /* int x = sc.nextInt();

        for(int i = 0 ; i<rows ; i++ ){
            for(int j = 0; j<cols ; j++){
                if(numbers[i][j] ==x){
                    System.out.println("X found at ( " + i + ", " +j + ")");
                }
            }
        }
 */

        System.out.println("-------------------------------->");

        int rows2 = sc.nextInt();
        int cols2 = sc.nextInt();



        int number2[][] = new int[rows][cols];
        for(int i = 0; i<rows2 ; i++){
            for(int j = 0; j<cols2 ; j++){
                number2[i][j] = sc.nextInt();
                 
            }
        }

        for(int i =0 ; i<rows2 ; i++){
              for(int j = 0; j<cols2 ; j++){
                System.out.print(number2[i][j] +" ");
            }
            System.out.println();
        }

        int sum =0;
        for(int k=0; k<=rows ; k++ ){
            for(int l = k ; k<=cols ; k++){
                
            }
        }


        
         
        
    }

    
}
