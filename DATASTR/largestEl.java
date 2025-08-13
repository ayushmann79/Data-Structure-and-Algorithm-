package DATASTR;
import java.util.Arrays;
import java.util.*;
 class largestEl {
    public static  int findLargest(int[] arr){
        int max = arr[0];
        for(int i=1 ; i<arr.length ; i++){
           
                if(arr[i]>max){
                 max = arr[i];
                }        
        }
        return max;
         
        
    }

    public static int secondLargest(int[] a , int n){
        int largest = a[0];
        int slargest = -1;

        for(int i = 1 ; i<n ; i++){
            if(a[i]>largest){
            largest= a[i];
        }
        else if(a[i]<largest && a[i]>slargest){
            slargest = a[i];
        }
    }
    return slargest;
    }


    public static  int findSmallest(int[] arr){
        int min = arr[0];
        for(int i=1 ; i<arr.length ; i++){
           
                if(arr[i]<min){
                 min = arr[i];
                }        
        }
        return min;
         
        
    }

    public static  int secondSmallest(int[] a , int n){
        int smallest = a[0];
        int ssmallest = -1;
        for(int i=0;i<n;i++){
            if(a[i]<smallest){
                ssmallest = smallest;
                smallest = a[i];
            }
            else if(a[i]!= smallest && a[i]<ssmallest){
                
                smallest = a[i];
            }
        }
        return smallest;
    } 

    public static void main(String[] args) {
        int[] arr = {99,68,87,75,45,66};
        int n = arr.length;
        int result = secondSmallest(arr , n);
         
        System.out.println(result);
        
    }
 }
    
         

