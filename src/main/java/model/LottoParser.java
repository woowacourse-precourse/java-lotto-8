package model;

import java.util.Arrays;
import java.util.List;

public final class LottoParser {
    private static final String DEFAULT_DELIMITERS = "\\s*,\\s*";

    public static List<Integer> lottoParser(String input) {
        return Arrays.stream(input.split(DEFAULT_DELIMITERS))
                .map(Integer::parseInt)
                .toList();
    }
}
