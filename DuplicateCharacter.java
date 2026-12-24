import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharacter {

    public static void main(String[] args) {
        Map<String, String> valuesByKey = new LinkedHashMap<>();
        valuesByKey.put("sun", "magician");
        valuesByKey.put("saturn", "death");
        valuesByKey.put("mercury", "venus");
        valuesByKey.put("mercury", "saturn");


        System.out.println(findDuplicateCharacters(valuesByKey));
    }

    public static Set<Character> findDuplicateCharacters(Map<?, String> map) {
        Objects.requireNonNull(map, "map must not be null");

        Map<Character, Long> characterCounts = map.values().stream()
                .filter(Objects::nonNull)
                .flatMap(value -> value.chars()
                        .mapToObj(character -> (char) character))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()));

        return characterCounts.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
