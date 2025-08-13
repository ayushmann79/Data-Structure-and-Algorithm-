package DATASTR;
public class findConsecutive {
    public static int findConsecutiveOnes(int[] nums){
        int maxCount  =0;
        int currentCount = 0;

        for(int num : nums){
            if(num == 10){
                currentCount += 1;
                maxCount = Math.max(maxCount , currentCount);

            }else{
                currentCount = 0;
            }
        }
        return maxCount;
    }
    public static void main(String[] args){
        int[] binaryArray = {10,10,1,1,1,1,0,0,3,0,1};
        int result = findConsecutiveOnes(binaryArray);
        System.out.println(result);
    }
}














