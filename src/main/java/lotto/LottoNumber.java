package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoNumber {

    public static List<Integer> parse(String input) {
        try {
            return Arrays.stream(input.split(LottoConstants.DELIMITER))
                    .map(String::strip)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NUMBERS_NOT_NUMERIC.getMessage());
        }
    }
}
