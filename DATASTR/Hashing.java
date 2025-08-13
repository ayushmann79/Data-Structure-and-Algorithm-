package DATASTR;
import java.util.HashSet;

public class Hashing {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(5);
        set.add(7);
        set.add(9);
        set.remove(7);
      //  System.out.println(set.contains(1));
        System.out.println(set);
        if (set.contains(1)) {
            System.out.println("Set contains 1");
        }
        if (!set.contains(6)) {
            System.out.println("Set does not contain 6");
        }

        set.remove(2);
        if (!set.contains(2)) {
            System.out.println("Set doesnt contains 2");
        }
    }
}
