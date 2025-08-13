package DATASTR;
import java.util.*;
public class rotateArray {
    
    static void rotate(int[] arr){
        int start=0;
        int end = arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start] = arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    static int printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"->");
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println("Array");
        printArr(arr);

        System.out.println();
        System.out.println("Array in reverse order");
        rotate(arr);
        printArr(arr);
    }
}


