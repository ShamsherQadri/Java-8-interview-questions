package first_Element_Of_The_List;

import java.util.List;

public class firstElementOfTheList {
    public static void main(String[] args) {
        List<Integer> input = List.of(1, 11, 3, 142, 52, 36, 17, 28, 59);

        Integer output = input.stream().
                findFirst().orElse(-1);

        System.out.println(output);
    }
}
