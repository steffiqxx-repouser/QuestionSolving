import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Java8StreamUseCases {

    public static void main(String[] args) {
        List<String> firstList = Arrays.asList("Java", "Python", "JavaScript", "C++");
        List<String> secondList = Arrays.asList("Python", "C#", "Java", "Ruby");

        Set<String> secondSet = new HashSet<>(secondList);
        List<String> commonStrings = firstList.stream()
                .filter(secondSet::contains)
                .distinct()
                .collect(Collectors.toList());

        System.out.println(commonStrings);
    }
}