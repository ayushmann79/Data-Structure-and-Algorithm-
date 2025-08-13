package DATASTR;
public class linears {
    static int  search(int arr[], int target){
        int n = arr.length;
         
        for(int i=0;i<n ;i++){
            if(arr[i]==target){
                return i;
            }
             
        }
        return -1;
    }

    public static void main(String[] args){
        int arr[] = {1,5,8,9,6};
        int target = 9;
        int result = search(arr , target);
        System.out.println(result);
    }
}
