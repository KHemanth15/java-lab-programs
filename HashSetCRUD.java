import java.util.*;

class HashSetCRUD {
    public static void main(String args[]) {
        HashSet<String> hs = new HashSet<>();

        // Create
        hs.add("India");
        hs.add("Russia");
        hs.add("South Africa");
        System.out.println("After Adding: " + hs);

        // Read
        for (String s : hs) {
            System.out.println(s);
        }

        // Update
        hs.remove("South Africa");
        hs.add("UK");
        System.out.println("Updated set: " + hs);

        // Delete
        hs.remove("Russia");
        System.out.println("After Deletion: " + hs);
    }
}