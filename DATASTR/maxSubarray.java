package DATASTR;
import java.util.*;
public class maxSubarray {
  public  static int maxSub(int[] arr){
       /*  int maxSoFar = arr[0];
        int maxEndingHere = arr[0];
        
        for(int i=0 ; i<arr.length ; i++){
        maxEndingHere = Math.max(arr[i] , maxEndingHere+arr[i]);
        maxSoFar = Math.max(maxSoFar, maxEndingHere);
             
        }return maxSoFar;*/

        int sum =0 ;
        int max = 0;
        for(int i =0;i<arr.length ; i++){
            sum+= arr[i];

            if(sum>max){
                max = sum;
            }
            if(sum<0){
                sum =0;
            }
        }
        return max;

    } 



    public static void   main(String[] args){
        int[] arr = {-2,-3,4,-1,-2,1,5,-3};
        System.out.println(maxSub(arr));
    }
}
