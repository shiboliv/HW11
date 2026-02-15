package task12;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EvenOdd {
    public String formatNames(List<String> names) {
        return IntStream
                .range(0, names.size())
                .filter(i -> i % 2 != 0)
                .mapToObj(i -> i + ". " + names.get(i))
                .collect(Collectors.joining(", "));
    }
    public List<String> reversed(List<String> names) {
        return names.stream()
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .toList();
    }
    public static void main(String[] args) {
        List<String> names = List.of("FJj", "sdfkj", "Fjalkj", "HFkal");
        EvenOdd evenOdd = new EvenOdd();
        String result = evenOdd.formatNames(names);
        String result2 = evenOdd.reversed(names).toString();
        System.out.println(result);
        System.out.println(result2);
    }
}
