package find_all_Even_number_in_list_of_integer;

import java.util.List;

public class findAllEvenNumbersInListOfInteger {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        List<Integer> output = input.stream().filter(x -> x % 2 == 0).toList();

        System.out.println(output);
    }
}