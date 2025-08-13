package DATASTR;
import java.util.*;

public class median {
    public static double findmedian(int arr1[] , int arr2[] ){
        int n1 = arr1.length;
        int n2 = arr2.length;
        int n = n1 + n2;

        List<Integer> arr3 = new ArrayList<>();

        int i =0 ,j=0, k=0;

        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                arr3.add(arr1[i++]);
            }else {
                arr3.add(arr2[j++]);
            }
        }

        while (i<n1){
            arr3.add(arr1[i++]);
        }
        while(j<n2){
            arr3.add(arr2[j++]);
        }

        if(n%2==1){
            return(double) arr3.get(n/2);
        }

        double median = ((double) arr3.get(n/2)+ (double) arr3.get((n/2)-1)) / 2.0;
        return median ;

        

    } 

    public static void main(String[] args) {
        int[] arr1 = { 1 , 3 ,5 ,8};
        int[] arr2 = {2,3,6,8};
        System.out.println("The median of two sorted array are"+ findmedian(arr1 , arr2));
    }
}
