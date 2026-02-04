package sort;

import java.util.List;

public class sortAscending {
    public static void main(String[] args) {
        List<Integer> input = List.of(5, 2, 8, 1, 3);
        List<Integer> output = input.stream().sorted().toList();
        System.out.println(output);
    }
}
