package task3;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Array {
    public String sort(String[] unsort) {
        return Arrays.stream(unsort)
                .flatMap(s -> Arrays.stream(s.split(",")))
                .map(String::trim)
                .map(Integer::parseInt)
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
    }
    public static void main(String[] args) {
        String[] nums = {"1, 2, 0", "4, 5"};
        Array array = new Array();
        String res = array.sort(nums);
        System.out.println(res);
    }
}
