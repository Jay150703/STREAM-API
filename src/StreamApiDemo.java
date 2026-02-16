import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiDemo {

    public static void main(String[] args) {

        System.out.println("Java 8 Stream API - UC 2.9");

        List<Integer> numbers =
                Arrays.asList(5, 3, 1, 4, 2);

        List<Integer> sorted =
                numbers.stream()
                        .sorted()
                        .collect(Collectors.toList());

        System.out.println(sorted);
    }
}
