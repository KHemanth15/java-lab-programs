import java.util.*;

class ListStrings {
    public static void main(String args[]) {
        ArrayList<String> li = new ArrayList<>();

        // Add elements
        li.add("teja");
        li.add("lucky");
        li.add("uday");
        System.out.println(li);
        System.out.println("Added elements into Created List: " + li);

        // Read
        System.out.println("Get Specified element from list: " + li.get(2));

        // Update
        li.set(0, "C++");
        System.out.println("Updated List: " + li);

        // Delete
        li.remove(2);
        System.out.println("After Deletion: " + li);
    }
}