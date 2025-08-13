package DATASTR;
import java.util.*;
public class findUnion {
    public static void main(String[] args){
        int[] arr1 = { -1,0,12,2,6,7,9};
        int[] arr2 = { 2,3,4,5,10,44,12};

        int[] unionArray = findUnion(arr1 , arr2);
        System.out.println(Arrays.toString(unionArray));
    }

    public static int[] findUnion(int[] arr1 , int[] arr2){
        int i=0 , j=0 ;
        ArrayList<Integer> unionList = new ArrayList<>();

        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                unionList.add(arr1[i]);
                i++;
            }
            else if(arr1[i]>arr2[j]){
                unionList.add(arr2[j]);
                j++;
            }
            else{
                unionList.add(arr1[i]);
                i++;
                j++;
            }
        }
        while(i<arr1.length){
            unionList.add(arr1[i]);
            i++;
        }

        while(j<arr2.length){
            unionList.add(arr2[j]);
            j++;
        }
        int[] unionArray = new int[unionList.size()];
        for(int k=0;k<unionList.size();k++){
            unionArray[k] = unionList.get(k);
        }
        return unionArray;
    }

    
    }
 
