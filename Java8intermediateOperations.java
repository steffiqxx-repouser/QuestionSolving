import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Java8intermediateOperations {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        List<Integer> evenNumberSums = IntStream.range(0, numbers.size() - 1)
                .filter(index -> numbers.get(index) % 2 == 0)
                .map(index -> numbers.get(index) + numbers.get(index + 1))
                .boxed()
                .collect(Collectors.toList());

        System.out.println(evenNumberSums);
    }
}
