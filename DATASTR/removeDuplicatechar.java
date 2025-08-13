package DATASTR;
import java.util.*;
public class removeDuplicatechar {
    public static void removeDuplicate(char[] str){
        if (str == null) return;
        int len = str.length;
        if (len < 2) return;
        boolean[] hit = new boolean[256];
        for (int i = 0; i < 256; ++i) {
        hit[i] = false;
         }
         hit[str[0]] = true;
         int tail = 1;
         for (int i = 1; i < len; ++i) {
         if (!hit[str[i]]) {
         str[tail] = str[i];
         ++tail;
         hit[str[i]] = true;
         }
     }
         str[tail] = 0;
    }

    public static void main(String[] args) {
        char[] ch= {'A', 'B','C','A','X','B'};
        int n = ch.length;
        for(int i=0; i<n ;  i++){
           System.out.println(removeDuplicate(ch));
        }
        
    }
}
