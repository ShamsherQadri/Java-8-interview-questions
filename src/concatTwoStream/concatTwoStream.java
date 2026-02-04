package concatTwoStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class concatTwoStream {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("my", "name", "is");
        List<String> list2 = Arrays.asList("shamsher", "alam");

        List<String> output = Stream.concat(list1.stream(), list2.stream()).toList();
        System.out.println(output);
    }
}
