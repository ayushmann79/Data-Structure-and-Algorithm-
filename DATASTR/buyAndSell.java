package DATASTR;

public class buyAndSell {
   public static void main(String[] args) {
    int arr[] = {7,1,5,3,9,4};
    int maxPro=maxProfit(arr);
    System.out.println("Max profit is :"+ maxPro);

   }

   static int maxProfit(int[] arr){
    int maxpro = 0;
    for(int i=0 ; i<arr.length ; i++){
        for(int j=i+1 ; j<arr.length ; j++){
            if(arr[j]>arr[i]){
                maxpro = Math.max(arr[j] - arr[i],maxpro);
            }
        }
    }
    return maxpro;
   }
}

