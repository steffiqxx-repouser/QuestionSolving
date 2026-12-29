import java.util.Arrays;
import java.util.Objects;

public class QuestionSolving {

    public static void main(String[] args) {
        check('w', NonRecurringCharacter.findFirstNonRecurringCharacter("swiss"));
        check('c', NonRecurringCharacter.findFirstNonRecurringCharacter("aabbc"));
        check(null, NonRecurringCharacter.findFirstNonRecurringCharacter("aabb"));

        check(Arrays.asList('w', 'c', null),
                NonRecurringCharacter.findFirstNonRecurringCharacters(
                        Arrays.asList("swiss", "aabbc", "aabb")));
        check(Arrays.asList('w', 'c', null),
                NonRecurringCharacter.findFirstNonRecurringCharacters(
                        new String[]{"swiss", "aabbc", "aabb"}));

        System.out.println("All NonRecurringCharacter checks passed.");
    }

    private static void check(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
