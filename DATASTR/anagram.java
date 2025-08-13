package DATASTR;
import java.util.*;

public class anagram {
    public static boolean isAnagram(String str1, String str2) {
       /*  str1= str1.replaceAll("\\s"," ").toLowerCase();
        str2= str2.replaceAll("\\s"," ").toLowerCase();
 */
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if(str1.length() != str2.length()){
            return false;
        }
        
        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

         Arrays.sort(ch1);
         Arrays.sort(ch2);
         
         return Arrays.equals(ch1, ch2);
    
    
    }

    public static void main(String[] args) {
        String str1 = "Porque";
        String str2 = "Qorpue";
        System.out.println(isAnagram(str1, str2));
    }
}
