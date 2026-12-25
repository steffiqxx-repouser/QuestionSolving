import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringOperationsInJava8 {

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("hello", "banana", "world", "programming");

        Map<String, String> result = strings.stream()
                .collect(Collectors.toMap(
                        StringOperationsInJava8::createCountKey,
                        StringOperationsInJava8::concatenateRecurringAndNonRecurringCharacters,
                        StringOperationsInJava8::concatWithSeparator,
                        LinkedHashMap::new));

        result.forEach((key, value) -> System.out.println(key + " -> " + value));
    }

    private static String createCountKey(String value) {
        Map<Character, Long> characterCounts = value.chars()
                .mapToObj(character -> (char) character)
                .collect(Collectors.groupingBy(
                        character -> character,
                        LinkedHashMap::new,
                        Collectors.counting()));

        long recurringCount = characterCounts.values().stream()
                .filter(count -> count > 1)
                .count();
        long nonRecurringCount = characterCounts.values().stream()
                .filter(count -> count == 1)
                .count();

        return "recurring=" + recurringCount + ", nonRecurring=" + nonRecurringCount;
    }

    private static String concatenateRecurringAndNonRecurringCharacters(String value) {
        Map<Character, Long> characterCounts = value.chars()
                .mapToObj(character -> (char) character)
                .collect(Collectors.groupingBy(
                        character -> character,
                        LinkedHashMap::new,
                        Collectors.counting()));

        String recurringCharacters = characterCounts.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> String.valueOf(entry.getKey()))
                .collect(Collectors.joining());
        String nonRecurringCharacters = characterCounts.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> String.valueOf(entry.getKey()))
                .collect(Collectors.joining());

        return recurringCharacters + nonRecurringCharacters;
    }

    private static String concatWithSeparator(String first, String second) {
        return first + ", " + second;
    }
}
