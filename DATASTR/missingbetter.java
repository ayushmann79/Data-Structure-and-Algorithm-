package DATASTR;

public class missingbetter {
    public static int[] findmiss(int[] a){
        int n = a.length;
        int[] hash = new int[n+1];

        for(int i=0 ; i<n ; i++){
            hash[a[i]]++;
        }
        int repeating = -1 ,missing =-1;
        for(int i=1;i<=n ;i++){
            if(hash[i]==2)repeating = i;
            else if(hash[i]==0) missing=i;

            if(repeating != -1 && missing !=-1)
            break;
        }
        int[] ans = {repeating , missing};
        return ans;

    }
    public static void main(String[] args){
        int[] a ={3,1,2,5,4,6,7,5};
        int[] ans = findmiss(a);
        System.out.println(ans[0]+" , "+ans[1]);
    }
}
