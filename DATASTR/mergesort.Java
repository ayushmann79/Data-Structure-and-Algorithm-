public class mergeSort{
    public static int merge(int A[] , int high , int low){
        int low = 0;
        int high = 0;
        int mid = (low+high)/2;
        if(low<high){
             merge(low , mid);
             merge(mid+1,high);
             merge(low,mid,high);
        }
    }
    static void printArray(int A[]) {
        int n = A.length;
        for (int i = 0; i < n; ++i)
            System.out.print(A[i] + " ");
        System.out.println();
    }
}
static void merge(int arr[], int l, int m, int r) {
    
    int n1 = m - l + 1;
    int n2 = r - m;

     
    int L[] = new int[n1];
    int R[] = new int[n2];

    
    for (int i = 0; i < n1; ++i)
        L[i] = arr[l + i];
    for (int j = 0; j < n2; ++j)
        R[j] = arr[m + 1 + j];

     
    int i = 0, j = 0;

    
    int k = l;
    while (i < n1 && j < n2) {
        if (L[i] <= R[j]) {
            arr[k] = L[i];
            i++;
        } else {
            arr[k] = R[j];
            j++;
        }
        k++;
    }

     
    while (i < n1) {
        arr[k] = L[i];
        i++;
        k++;
    }

    
    while (j < n2) {
        arr[k] = R[j];
        j++;
        k++;
    }
}