package lab2;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("pow(2, 5) = " + Tasks.pow(2, 5));
        System.out.println("gcd(36, 24) = " + Tasks.gcd(36, 24));
        System.out.println("minDigit(5832) = " + Tasks.minDigit(5832));
        System.out.println("fibb(10) = " + Tasks.fibb(10));
        System.out.println(Tasks.pluralizeRecords(21));

        List<Map<String, Object>> array = List.of(
                Map.of("name", "Анна", "age", 21),
                Map.of("name", "Борис", "age", 19),
                Map.of("name", "Вера", "age", 20));
        System.out.println("Исходный массив: " + array);
        System.out.println("По возрасту: " + Tasks.getSortedArray(array, "age"));

        System.out.println(Tasks.cesar("эзтыхз фзъзъз", 8, "decode"));
    }
}
