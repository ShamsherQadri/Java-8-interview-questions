package find_out_all_the_numbers_starting_with_1;

import java.util.List;
import java.util.stream.Collectors;

public class findOutAllTheNumbersStartingWith1 {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 11, 3, 142, 52, 36, 17, 28, 59);

        List<Integer> output = input.stream().
                map(x -> x + "").
                filter(x -> x.startsWith("1")).
                map(Integer::parseInt).
                collect(Collectors.toList());

        System.out.println(output);
    }
}