import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesArraylist {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(1, 10, 1, 2, 2, 3, 3, 10, 3, 4, 5, 5));
        ArrayList<Integer> wdal = WithoutDuplicateArrayList(al);

        System.out.println("Original List: " + al);
        System.out.println("List without Duplicates: " + wdal);
    }

    public static ArrayList<Integer> WithoutDuplicateArrayList(ArrayList<Integer> al) {
        Set<Integer> s = new LinkedHashSet<Integer>(al);
        return new ArrayList<Integer>(s);
    }
}
