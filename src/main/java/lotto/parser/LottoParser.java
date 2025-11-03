package lotto.parser;

import java.util.Arrays;
import java.util.List;
import lotto.domain.Lotto;
import lotto.util.NumberUtil;
import lotto.util.StringUtil;

public final class LottoParser {

    private static final String DELIMITER = ",";

    private LottoParser() {
    }

    public static Lotto parse(String rawNumbers) {
        String[] tokens = rawNumbers.split(DELIMITER);
        List<Integer> numbers = getNumbers(tokens);
        return new Lotto(numbers);
    }

    private static List<Integer> getNumbers(String[] tokens) {
        return Arrays.stream(tokens)
                .map(String::trim)
                .filter(StringUtil::hasText)
                .map(NumberUtil::parseInt)
                .toList();
    }
}
