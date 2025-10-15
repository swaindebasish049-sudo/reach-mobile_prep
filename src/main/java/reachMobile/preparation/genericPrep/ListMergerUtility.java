package reachMobile.preparation.genericPrep;


import java.util.*;

public class ListMergerUtility {
    public static <T> List<T> mergeAndRemoveDuplicates(List<T> list1, List<T> list2) {
        Set<T> set = new LinkedHashSet<>(list1);
        set.addAll(list2);
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);
        List<Integer> merged = mergeAndRemoveDuplicates(list1, list2);
        System.out.println("Merged List: " + merged);
    }
}

