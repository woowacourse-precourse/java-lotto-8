package lotto.util;

import java.util.List;
import java.util.stream.Collectors;

public final class LottoConverter {

    public static final String SEPARATOR_WITH_SPACE = ", ";

    private LottoConverter() {
    }

    public static int stringToInt(String input) {
        return Integer.parseInt(input);
    }

    public static String integerListToString(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(SEPARATOR_WITH_SPACE));
    }

}