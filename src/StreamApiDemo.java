import java.util.Arrays;
import java.util.List;

public class StreamApiDemo {

    public static void main(String[] args) {

        System.out.println("Java 8 Stream API - UC 2.2");

        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 4, 5);

        numbers.stream()
                .map(n -> n * 2)
                .forEach(System.out::println);
    }
}
