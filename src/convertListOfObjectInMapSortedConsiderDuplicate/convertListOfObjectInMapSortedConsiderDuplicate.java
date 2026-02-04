package convertListOfObjectInMapSortedConsiderDuplicate;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class convertListOfObjectInMapSortedConsiderDuplicate {
    public static void main(String[] args) {
        List<Notes> noteList = new ArrayList<>();
        noteList.add(new Notes(1, "note1", 11));
        noteList.add(new Notes(2, "note2", 22));
        noteList.add(new Notes(3, "note3", 33));
        noteList.add(new Notes(4, "note4", 44));
        noteList.add(new Notes(5, "note5", 55));

        noteList.add(new Notes(6, "note4", 66));

        Map<Integer, Notes> output = noteList.stream()
                .sorted(Comparator.comparingInt(Notes::getId).reversed())
                .collect(Collectors.toMap(
                        Notes::getId,
                        Function.identity(),
                        (oldValue, _) -> oldValue,
                        LinkedHashMap::new)
                );

        System.out.println(output);
    }
}

class Notes {
    int id;
    String name;
    int price;

    public Notes(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Notes{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
