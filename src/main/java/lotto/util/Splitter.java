package lotto.util;

import java.util.Arrays;
import java.util.List;

public class Splitter {
    private static final String DELIMITER = ",";

    public static List<Integer> convertToNumbers(String value) {
        String[] values = value.split(DELIMITER);
        return Arrays.stream(values)
                .map(Splitter::validateNumberFormat)
                .toList();
    }

    private static int validateNumberFormat(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
