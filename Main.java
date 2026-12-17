import java.util.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        InsertionSort<Integer> intSort = new InsertionSort<>();
        List<Integer> numbers = new ArrayList<>(
                List.of(5, 2, 8, 1, 3)
        );
        intSort.sort(numbers);
        System.out.println(numbers);

        InsertionSort<String> stringSort = new InsertionSort<>();
        List<String> words = new ArrayList<>(
                List.of("Vasya", "Anton", "Dima")
        );
        stringSort.sort(words);
        System.out.println(words);

        InsertionSort<LocalDateTime> dateSort = new InsertionSort<>();
        List<LocalDateTime> dates = new ArrayList<>(
                List.of(
                        LocalDateTime.parse("2026-12-14T10:00:00"),
                        LocalDateTime.parse("2025-01-01T12:00:00"),
                        LocalDateTime.parse("2026-01-01T08:00:00")
                )
        );
        dateSort.sort(dates);
        System.out.println(dates);

        InsertionSort<Student> studentSort = new InsertionSort<>();
        List<Student> students = new ArrayList<>(
                List.of(
                        new Student("Asya", 22),
                        new Student("Anton", 22),
                        new Student("Dima", 20)
                )
        );
        studentSort.sort(students);
        System.out.println(students);

        InsertionSort<UUID> uuidSort = new InsertionSort<>();
        List<UUID> uuids = new ArrayList<>(
                List.of(
                        UUID.fromString("ddddd-ffff-ffff-ffff-ffffffffffff"),
                        UUID.fromString("00000000-0000-0000-0000-000000000001"),
                        UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa")
                )
        );
        uuidSort.sort(uuids);
        System.out.println(uuids);
    }
}