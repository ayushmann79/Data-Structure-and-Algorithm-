package DATASTR;
import java.util.*;
public class rowWithMax1s {
    public static int rowWithMax(ArrayList<ArrayList<Integer>> matrix , int n , int m ){
        int cnt_maxt = 0;
        int index = -1;

        for(int i=0 ; i< n ; i++){
            int cnt_ones = 0;
            for(int j=0;j<m;j++){
                cnt_ones += matrix.get(i).get(j);
            }
            if(cnt_ones > cnt_maxt){
                cnt_maxt = cnt_ones;
                index = i;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        matrix.add(new ArrayList<>(Arrays.asList(1, 1, 1)));
        matrix.add(new ArrayList<>(Arrays.asList(0, 0, 1)));
        matrix.add(new ArrayList<>(Arrays.asList(0, 0, 0)));

        int n = 3, m = 3;
        System.out.println("The row with the maximum number of 1's is: " +
                           rowWithMax(matrix, n, m));
    }
}
