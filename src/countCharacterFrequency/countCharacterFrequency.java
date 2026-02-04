package countCharacterFrequency;

import java.util.HashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countCharacterFrequency {
    public static void main(String[] args) {
        String input = "My name is Shamsher Alam";
        HashMap<Character, Long> map = input.chars()
                .mapToObj(x -> Character.toLowerCase((char) x))
                .filter(Character::isLetter)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        HashMap::new,
                        Collectors.counting()
                ));
        System.out.println(map);
    }
}
