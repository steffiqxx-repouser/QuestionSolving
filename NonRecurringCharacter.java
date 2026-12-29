import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NonRecurringCharacter {

    public static Character findFirstNonRecurringCharacter(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char character : value.toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static List<Character> findFirstNonRecurringCharacters(List<String> values) {
        List<Character> results = new ArrayList<>();
        if (values == null) {
            return results;
        }

        for (String value : values) {
            results.add(findFirstNonRecurringCharacter(value));
        }
        return results;
    }

    public static List<Character> findFirstNonRecurringCharacters(String[] values) {
        List<Character> results = new ArrayList<>();
        if (values == null) {
            return results;
        }

        for (String value : values) {
            results.add(findFirstNonRecurringCharacter(value));
        }
        return results;
    }

    public static void main(String[] args) {
        System.out.println(findFirstNonRecurringCharacter("swiss"));
        System.out.println(findFirstNonRecurringCharacters(
                java.util.Arrays.asList("swiss", "aabbc", "aabb")));
        System.out.println(findFirstNonRecurringCharacters(
                new String[]{"swiss", "aabbc", "aabb"}));
    }
}
