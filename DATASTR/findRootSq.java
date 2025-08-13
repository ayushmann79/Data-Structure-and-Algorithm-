package DATASTR;

import java.util.*;

public class findRootSq{
    public static int floorSqrt(int n ){
        /* int ans =0;

        for(long i=1;i<=n ; i++){
            long val  = i*i;
            if(val<=(long)n){
                ans = (int)i;
            }else{
                break;
            }
        }return ans ; */
         
            int ans = (int) Math.sqrt(n);
            return ans;
        }
    
    public static void main(String[] args) {
        int n=36;
        int ans = floorSqrt(n);
        System.out.println("The floor of square root of "+n+" is: "+ans);
    }
}