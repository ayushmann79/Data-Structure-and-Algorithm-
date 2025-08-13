package DATASTR;
public class findallSubarrayFromSum {
    static int findSubarray(int arr[] , int k){
        int n = arr.length;
        int cnt = 0;

        for(int i=0 ; i<n ; i++){
            int sum =0;
            for(int j=i ; j<n ;j++){
                sum += arr[j];

                if(sum==k)
                cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args){
        int[] arr = {3,1,2,4,2,6,4,1,2,1,2};
        int k=2;
        int cnt = findSubarray(arr , k);
        System.out.println("The number of subarrays is :"+ cnt);
    }
}
