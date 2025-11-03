package lotto.parser;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lotto.domain.Lotto;
import lotto.util.Messages;

public class InputParser {
    // 상수
    private static final String COMMA = ",";

    // 멤버/생성자 없음

    // 메서드
    public static long parseAmount(String line) {
        String trimmed = requireNonBlank(line);
        long amount = parseLongStrict(trimmed);
        validateAmount(amount);
        return amount;
    }

    public static List<Integer> parseWinningNumbers(String line) {
        String trimmed = requireNonBlank(line);
        String[] tokens = trimmed.split(Pattern.quote(COMMA), -1);
        if (tokens.length != Lotto.LOTTO_SIZE) {
            throw new IllegalArgumentException(Messages.ERR_WINNING_COUNT);
        }
        List<Integer> numbers = new ArrayList<>();
        for (String t : tokens) {
            numbers.add(parseIntToken(t));
        }
        // Lotto 생성자에서 범위/중복/개수 검증
        return new lotto.domain.Lotto(numbers).numbers();
    }

    public static int parseBonusNumber(String line) {
        String trimmed = requireNonBlank(line);
        return (int) parseLongStrict(trimmed);
    }

    private static String requireNonBlank(String line) {
        if (line == null) {
            throw new IllegalArgumentException(Messages.ERR_TOKEN_EMPTY);
        }
        String t = line.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException(Messages.ERR_TOKEN_EMPTY);
        }
        return t;
    }

    private static int parseIntToken(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException(Messages.ERR_TOKEN_EMPTY);
        }
        try {
            return Integer.parseInt(token.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Messages.ERR_NUMBER_FORMAT);
        }
    }

    private static long parseLongStrict(String s) {
        try {
            return Long.parseLong(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Messages.ERR_AMOUNT_NUMBER);
        }
    }

    private static void validateAmount(long amount) {
        if (amount < 1000) {
            throw new IllegalArgumentException(Messages.ERR_AMOUNT_POSITIVE);
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(Messages.ERR_AMOUNT_UNIT);
        }
    }
}
