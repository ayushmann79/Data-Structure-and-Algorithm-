package DATASTR;
import java.util.*;
public class LLa {
    public static void main(String[] args){
        LinkedList<String> list = new LinkedList<String>();

        list.addFirst("a");
        list.addFirst("is");
        System.out.println(list);

        list.addLast("you");
        list.add("tube");
        System.out.println(list);

         System.out.println(list.size());

      for(int i = 0 ;i <list.size(); i++){
            System.out.print(list.get(i)+"->");
        }
        System.out.print("null");

        list.removeFirst();
        System.out.println(list);  
    }
}
