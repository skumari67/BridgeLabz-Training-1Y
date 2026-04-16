
import java.util.*;

public class duplicate {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(20);

        // Using Set to remove duplicates
        Set<Integer> set = new LinkedHashSet<>(list);

        // Convert Set back to ArrayList
        ArrayList<Integer> uniqueList = new ArrayList<>(set);

        // Output
        System.out.println("Original List: " + list);
        System.out.println("After Removing Duplicates: " + uniqueList);
    }
}