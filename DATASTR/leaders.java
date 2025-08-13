package DATASTR;
import java.util.*;
public class leaders {
    static void getLeader(int[] arr){
        int n = arr.length;
         
       ArrayList<Integer> leaders = new ArrayList<>();
        int maxFromRight = arr[n-1];
        leaders.add(maxFromRight);

        for(int i = n-2 ;i>=0 ;i-- ){
            if(arr[i]>maxFromRight){
                maxFromRight = arr[i];
                leaders.add(maxFromRight);
            }
        }
        for(int i=leaders.size()-1;i>=0;i--){
            System.out.print(leaders.get(i)+" ");
        }

    }
    public static void main(String[] args) {
        int arr[] = {10,22,12,3,0,6};
        getLeader(arr);
         
    }
}
