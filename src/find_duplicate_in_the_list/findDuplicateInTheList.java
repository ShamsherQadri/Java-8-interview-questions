package find_duplicate_in_the_list;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class findDuplicateInTheList {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 11, 11, 4, 2, 36, 1, 28, 59);
        Set<Integer> set = new HashSet<>();
        List<Integer> output = input.stream().
                filter(x -> !set.add(x)).
                toList();
        System.out.println(output);
    }
}
