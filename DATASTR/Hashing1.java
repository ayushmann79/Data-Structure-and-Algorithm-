package DATASTR;
import java.util.*;
public class Hashing1 {
    public static void main(String[] args){
        HashMap<String , Integer> map = new HashMap<>();
        map.put("America" , 30);
        map.put("India " , 130);
        map.put("China" , 180);
        System.out.println(map);

        map.put("China", 200);
        System.out.println(map);

        if(map.containsKey("China")){
            System.out.println("Yes it does");
        }
        else{
            System.out.println(" it does't");
        }

        System.out.println(map.get("China"));

        System.out.println();
        System.out.println();

        System.out.println();

        for(Map.Entry<String , Integer> c : map.entrySet()){
            System.out.println(c.getKey());
            System.out.println(c.getValue());
        }
    }
}
