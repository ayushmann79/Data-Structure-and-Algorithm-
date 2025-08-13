package DATASTR;
import java.util.*;
public class linkedReverse{
     public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> list1 = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(6);
        list.add(7);
        System.out.println(list);
       System.out.println( list.reversed());
         list.remove(3);
         System.out.println(list);
        list.add(3 ,2);
        System.out.println(list);
        System.out.println(list.removeFirstOccurrence(2));
        System.out.println(list);

        


     }
}