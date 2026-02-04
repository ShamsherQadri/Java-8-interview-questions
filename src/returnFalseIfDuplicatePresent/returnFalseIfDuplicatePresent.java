package returnFalseIfDuplicatePresent;

import java.util.Arrays;

public class returnFalseIfDuplicatePresent {

    public static void main(String[] args) {
        String input = "My name is shamsher";
        boolean output = input.chars()
                .mapToObj(c -> Character.toLowerCase((char) c))
                .distinct()
                .count() == input.length();
        System.out.println("In String: " + output);

        int[] integerArray = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        output = Arrays.stream(integerArray)
                .distinct()
                .count() == integerArray.length;

        System.out.println("In Integer: " + output);
    }
}
