package totalNumberOfElement;

import java.util.List;

public class totalNumberOfElement {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 11, 3, 142, 52, 36, 17, 28, 59);
        int output = input.size();
        //Long output = input.stream().count();  -------- another way
        System.out.println(output);
    }
}
