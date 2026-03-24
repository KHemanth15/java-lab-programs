import java.util.*;

class TreeSetCRUD {
    public static void main(String args[]) {
        TreeSet<Integer> hs = new TreeSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(30);

        System.out.println("After Adding: " + hs);

        System.out.println("Read Elements from TreeSet: ");
        for (Integer s : hs) {
            System.out.println(s);
        }

        hs.remove(30);
        hs.add(25);
        System.out.println("Updated Set: " + hs);

        hs.remove(10);
        System.out.println("After Deletion: " + hs);
    }
}