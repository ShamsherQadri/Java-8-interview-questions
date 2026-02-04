package LocalDate;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class getLocalDate {

    public static void main(String[] args) {

        System.out.println("Current Local Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));

        System.out.println("Current Local Time: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));

        System.out.println("Current Local Date and Time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
    }
}
