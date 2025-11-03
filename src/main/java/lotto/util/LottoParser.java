package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.common.exception.ErrorMessage;

public class LottoParser {
    private static final String DELIMITER = ",";

    public static List<Integer> parseWinningNumbers(final String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.message());
        }

        return Arrays.stream(raw.split(DELIMITER))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public static int parseBonusNumber(final String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.message());
        }

        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.message());
        }

        return Integer.parseInt(trimmed);
    }

    private LottoParser() {
    }
}
