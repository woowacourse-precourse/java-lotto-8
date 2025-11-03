package lotto.model.parser;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumberParser {
    public static List<Integer> splitStringToList(String winningNumbers) {
        String[] numbers = winningNumbers.split(",");

        return Arrays.stream(numbers)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}