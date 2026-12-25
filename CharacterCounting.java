import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCounting {

    public static void main(String[] args) {
        Path inputPath = Paths.get("input.txt");

        try {
            String content = new String(
                    Files.readAllBytes(inputPath),
                    StandardCharsets.UTF_8);
            Map<Character, Long> characterOccurrences = new LinkedHashMap<>();

            content.chars()
                    .mapToObj(character -> (char) character)
                    .forEach(character -> characterOccurrences.merge(character, 1L, Long::sum));

            characterOccurrences.forEach((character, count) ->
                    System.out.println(displayCharacter(character) + ": " + count));
        } catch (IOException exception) {
            System.err.println("Could not read " + inputPath + ": " + exception.getMessage());
        }
    }

    private static String displayCharacter(char character) {
        switch (character) {
            case '\n':
                return "\\n";
            case '\r':
                return "\\r";
            case '\t':
                return "\\t";
            case ' ':
                return "<space>";
            default:
                return String.valueOf(character);
        }
    }
}
