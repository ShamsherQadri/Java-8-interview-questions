package maximumInList;

import java.util.List;

public class maximumInList {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 11, 3, 142, 52, 36, 17, 28, 59);
        Integer output = input.stream().max(Integer::compare).orElse(Integer.MIN_VALUE);
        System.out.println(output);
    }
}
