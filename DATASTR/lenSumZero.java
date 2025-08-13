package DATASTR;
import java.util.*;
public class lenSumZero {
    
    public static int sum(int arr[]){
        int max=0;
        for(int i=0;i<arr.length;i++){
        int sum = 0;
        for(int j=i;j<arr.length;++j){
            sum += arr[j];
            if(sum==1){
                max = Math.max(max,j-i+1);
            }
        }
    }
    return max;
}
public static void main(String[] args) {
    int arr[] = {1,2,3,-4,-1,2,4};
    int ans = sum(arr);
    System.out.println(ans);
}
}
