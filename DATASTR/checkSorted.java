package DATASTR;
import java.util.*;
public class checkSorted {
    
    static boolean checkSort(int arr[]){
        
        for(int i=1 ; i<arr.length; i++){
            if(arr[i-1]>arr[i]){
                return false;
            }
             
        }
        return true;
    }

     

    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        boolean result = checkSort(arr);
        System.out.println(result);
    }
}
