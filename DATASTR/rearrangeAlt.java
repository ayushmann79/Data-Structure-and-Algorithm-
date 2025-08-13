package DATASTR;
import java.util.*;
public class rearrangeAlt {
    
    public static int[] rearrnge(int[] arr, int n){
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();

        for(int i=0 ; i<n ; i++){
            if(arr[i]>0) pos.add(arr[i]);
            else neg.add(arr[i]);
        }

        for(int i=0 ; i<n/2 ; i++){
            arr[2*i] = pos.get(i);
            arr[2*i+1] = neg.get(i);
        }

        return arr;
    }

    public static void main(String[] args) {
        int n = 8;
        int arr[] = {1,2,3,4,-1,-5,-7,-9};
        int result[] = rearrnge(arr, n);

        for(int i=0 ; i<n ; i++){
            System.out.print(result[i]+"->");
        }
    }
}
