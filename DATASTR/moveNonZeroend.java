package DATASTR;
import java.util.Arrays;

public class moveNonZeroend {
    

    static void move(int arr[] ){
       int n = arr.length;
       int count = 0;

       for(int i=0;i<n ;i++){
        if(arr[i]!=0){
            arr[count++] = arr[i];
        }
       }
       while(count<n){
        arr[count++] = 0;
       }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,3,0,9,8,0,4,0};
        System.out.println("Original arraya"+Arrays.toString(arr));
        move(arr);
        System.out.println("Modified Array :"+Arrays.toString(arr) );
    }
}
