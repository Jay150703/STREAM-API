import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamApiDemo {

    public static void main(String[] args) {

        System.out.println("Java 8 Stream API - UC 2.5");

        List<Integer> numbers =
                Arrays.asList(1, 3, 5, 6, 8);

        Optional<Integer> firstEven =
                numbers.stream()
                        .filter(n -> n % 2 == 0)
                        .findFirst();

        firstEven.ifPresent(System.out::println);
    }
}
