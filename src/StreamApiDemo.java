import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamApiDemo {

    public static void main(String[] args) {

        System.out.println("Java 8 Stream API - UC 2.6");

        List<Integer> numbers =
                Arrays.asList(2, 4, 6, 8, 10);

        Optional<Integer> min =
                numbers.stream()
                        .min(Comparator.naturalOrder());

        Optional<Integer> max =
                numbers.stream()
                        .max(Comparator.naturalOrder());

        min.ifPresent(m -> System.out.println("Min: " + m));
        max.ifPresent(m -> System.out.println("Max: " + m));
    }
}
