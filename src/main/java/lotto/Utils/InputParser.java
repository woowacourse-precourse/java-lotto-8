package lotto.Utils;

import java.util.List;
import java.util.stream.Stream;

public class InputParser {
    private static final String DELIMITER = ",";

    public int parseInt(String input) {
        return Integer.parseInt(input);
    }

    public List<Integer> parseMultipleInt(String input) {
        return Stream.of(input.split(DELIMITER))
            .map(Integer::parseInt)
            .toList();
    }
}
