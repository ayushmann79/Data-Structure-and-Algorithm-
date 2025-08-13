package DATASTR;

public class twoSum {
    public static boolean twosum(int target , int arr[]){
        int n =arr.length;

        for(int i=0;i<n;i++){
            for(int j=i+1; j<n;j++){
                if(arr[i]+arr[j]==target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {1 , -1 ,0 , 2 ,4};
        int target = 8;
        boolean ans = twosum(target, arr);
        System.out.println(ans);
    }
}
