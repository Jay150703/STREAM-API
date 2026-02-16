import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApiDemo {

    public static void main(String[] args) {

        System.out.println("Java 8 Stream API - UC 2.3");

        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> doubled =
                numbers.stream()
                        .map(n -> n * 2)
                        .collect(Collectors.toList());

        System.out.println(doubled);
    }
}
