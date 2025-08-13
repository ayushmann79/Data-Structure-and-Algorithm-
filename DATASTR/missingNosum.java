package DATASTR;
import java.util.*;

public class missingNosum {

    static int missing(int n, int[] arr) {
        
        int sum = (n * (n + 1)) / 2;

         
        int s2 = 0;
        for (int i = 0; i < arr.length; i++) {
            s2 += arr[i];
        }

         
        return sum - s2;
    }

    public static void main(String[] args) {
         
        int arr[] = {1, 2, 3, 5 , 7};  
        int n = 5;  
        int ans = missing(n, arr);
        System.out.println("The missing number is: " + ans);
    }
}
