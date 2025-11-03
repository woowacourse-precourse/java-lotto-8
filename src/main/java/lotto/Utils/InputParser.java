package lotto.Utils;

import java.util.List;
import java.util.stream.Stream;

public class InputParser {

    public int parseInt(String input) {
        return Integer.parseInt(input);
    }

    public List<Integer> parseMultipleInt(String input, String separator) {
        return Stream.of(input.split(separator))
            .map(Integer::parseInt)
            .toList();
    }
}
