package DATASTR;
public class findMisssing {
    public static int findMissingNo(int[] nums){
        int n =nums.length+1;
        int totalSum = n*(n+1)/2;
        int arraySum = 0;

        for(int num: nums){
            arraySum+=num;
             
        }
        return totalSum- arraySum;
    }

    public static void main(String[] args){
        int arr[] = {1,2,4,5,6,7};
        int result = findMissingNo(arr);
        System.out.println(result);
    }
}
