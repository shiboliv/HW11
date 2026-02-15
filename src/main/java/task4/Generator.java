package task4;

import java.util.stream.Stream;

public class Generator {
    public static Stream<Long> lGenerator(long seed, long a, long c, long m) {
        return Stream.iterate(seed, x -> (a * x + c) % m);
    }
    public static void main(String[] args) {
        Generator.lGenerator(0L, 25214903917L, 11L, 1L << 48)
                .limit(10)
                .forEach(System.out::println);
    }
}
