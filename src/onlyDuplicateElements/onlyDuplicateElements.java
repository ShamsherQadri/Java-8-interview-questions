package onlyDuplicateElements;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class onlyDuplicateElements {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 1, 3, 3, 52, 4, 17, 28, 4);
        HashMap<Integer, Long> output = input.stream().filter(n -> Collections.frequency(input, n) > 1)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        HashMap::new,
                        Collectors.counting()
                ));
        System.out.println(output);
    }
}
