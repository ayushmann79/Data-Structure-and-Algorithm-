package DATASTR;

public class pascals {
    public static long nCr(int n , int r){
        long res = 1;

        for(int i=0 ;i<r ; i++){
            res= res*(n-i);
            res = res/(i+1);
        }
        return res;
    }

    public static  void pascalTriangle(int n){
        long ans =1;
        System.out.println(ans+ " ");

        for(int i =1 ; i<n; i++){
            ans = ans*(n-i);
            ans = ans/i;
            System.out.print(ans+ " ");
        }
        System.out.println();
    }

    public static int pascalTriangle(int r , int c){
        int element = (int)nCr(r-1 ,c-1);
        return element;
    }

    public static void main(String[] args) {
        int r =5;
        int c =3 ;
        int element = pascalTriangle(r, c);
        System.out.print("The element at position (r,c) is :"+element);

        int n = 5;
        pascalTriangle(n);
    }
}
