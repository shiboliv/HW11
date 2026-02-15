package task5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class Mixer {
    public static <T> Stream<T> zip(Stream<T> first, Stream<T> second) {
        Iterator<T> it1 = first.iterator();
        Iterator<T> it2 = second.iterator();
        List<T> result = new ArrayList<>();
        while (it1.hasNext() && it2.hasNext()) {
            result.add(it1.next());
            result.add(it2.next());
        }
        return result.stream();
    }
    public static void main(String[] args) {
        Stream<String> first = Stream.of("1", "2", "3");
        Stream<String> second = Stream.of("A", "B", "C", "D");
        zip(first, second)
                .forEach(System.out::println);

    }
}
