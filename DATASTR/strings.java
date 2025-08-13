package DATASTR;
import java.util.*;

public class strings{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        /* String firstName = sc.nextLine();
        String lastName = sc.nextLine();
        String fullName = firstName +" "+ lastName ;
        System.out.println("Your name is " + fullName);

        System.out.println(fullName.length());

        if(firstName.compareTo(lastName)){

        }

        for(int i = 0 ; i<fullName.length() ;i++){
            System.out.println(fullName.charAt(i));
        } */

        String name1 = "Tom";
        String name2 ="Tom";

        /* if(name1.compareTo(name2) ==0){
            System.out.println("Strings are equal");
        }else{
            System.out.println("strings are not equal : ");
        } */

        /* if(name1==name2){
            System.out.println("Strings are equal");
        }else{
            System.out.println("strings are not equal : ");
        }
 */

        String sentence = "My name is King Ragnar";
        String name = sentence.substring(11 ,11);
        System.out.println(name);
    }
}