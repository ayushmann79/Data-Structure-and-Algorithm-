package DATASTR;
import java.util.*;
public class removeDuplicate {
    public static int[] removeDup(int[] arr){
        Set<Integer> set = new HashSet<>();

        for(int num :arr){
            set.add(num);
        }

        int[] result = new int[set.size()];
        int index = 0;
        for(int num : set){
            result[index++] = num;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 1,2, 3, 4, 5, 2, 1};
        int[] result = removeDup(arr);
        
        // Print the result array
        System.out.println("Array after removing duplicates: " + Arrays.toString(result));
    }
}
