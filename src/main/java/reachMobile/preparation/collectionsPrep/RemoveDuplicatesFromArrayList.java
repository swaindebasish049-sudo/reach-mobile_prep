package reachMobile.preparation.collectionsPrep;


import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicatesFromArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 1, 4, 5, 3));
        System.out.println("Before: " + list);
        removeDuplicates(list);
        System.out.println("After: " + list);
    }

    public static void removeDuplicates(ArrayList<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            int j = i + 1;
            while (j < list.size()) {
                if (list.get(i).equals(list.get(j))) {
                    list.remove(j);
                } else {
                    j++;
                }
            }
        }
    }
}

