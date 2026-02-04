package sort;

import java.util.Collections;
import java.util.List;

public class sortDescending {
    public static void main(String[] args) {
        List<Integer> input = List.of(5, 2, 8, 1, 3);
        List<Integer> output = input.stream()
                .sorted(Collections.reverseOrder())
                .toList();
        System.out.println(output);
    }
}
