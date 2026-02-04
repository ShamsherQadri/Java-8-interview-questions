package findFirstRepeatedCharacter;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class findFirstRepeatedCharacter {
    public static void main(String[] args) {
        String input = "I am shamsher";

        char output = input.chars()
                .mapToObj(c -> Character.toLowerCase((char) c))
                .filter(Character::isLetter)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('\0');

        System.out.println(output);
    }
}
