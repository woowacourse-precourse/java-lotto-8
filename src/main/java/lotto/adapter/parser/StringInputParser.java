package lotto.adapter.parser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lotto.domain.model.Money;

public final class StringInputParser {
    private static final int MIN = 1, MAX = 45;
    private static final int REQUIRED_WIN_COUNT = 6;

    private static final String MSG_MONEY_INVALID = "구매 금액은 공백/부호/문자/콤마 없이 숫자만 입력해야 합니다.";
    private static final String MSG_MONEY_UNIT = "구매 금액은 1,000원 단위의 양의 정수여야 합니다.";
    private static final String MSG_WIN_SIX_FORMAT = "당첨 번호는 쉼표(,)로 구분된 정확히 6개의 숫자여야 합니다.";
    private static final String MSG_WIN_SIX_RANGE = "당첨 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_WIN_SIX_DUP = "당첨 번호는 중복될 수 없습니다.";
    private static final String MSG_BONUS_INVALID = "보너스 번호는 공백/부호/문자/콤마 없이 숫자만 입력해야 합니다.";
    private static final String MSG_BONUS_RANGE = "보너스 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_BONUS_DUP = "보너스 번호는 당첨 번호 6개와 중복될 수 없습니다.";

    private static final Pattern DIGITS_ONLY = Pattern.compile("^[0-9]+$");

    public Money parseMoney(String text) {
        String normalized = requireDigits(text, MSG_MONEY_INVALID);
        final long value = parseLongStrict(normalized);
        if (value <= 0 || value % 1_000 != 0) {
            throw new IllegalArgumentException(MSG_MONEY_UNIT);
        }
        return Money.of(value);
    }

    public List<Integer> parseWinningSix(String text) {
        final String[] tokens = tokensOrThrow(text);

        final Set<Integer> seen = new HashSet<>(REQUIRED_WIN_COUNT);
        final List<Integer> numbers = new ArrayList<>(REQUIRED_WIN_COUNT);

        for (String token : tokens) {
            final String normalized = requireDigits(token.trim(), MSG_WIN_SIX_FORMAT);
            final int n = parseIntStrict(normalized, MSG_WIN_SIX_FORMAT);
            requireRange(n, MSG_WIN_SIX_RANGE);
            if (!seen.add(n)) {
                throw new IllegalArgumentException(MSG_WIN_SIX_DUP);
            }
            numbers.add(n);
        }
        return numbers;
    }


    public int parseBonus(String text, List<Integer> winningSix) {
        final String normalized = requireDigits(text, MSG_BONUS_INVALID);
        final int bonus = parseIntStrict(normalized, MSG_BONUS_INVALID);
        requireRange(bonus, MSG_BONUS_RANGE);
        if (winningSix != null && winningSix.contains(bonus)) {
            throw new IllegalArgumentException(MSG_BONUS_DUP);
        }
        return bonus;
    }

    private static String[] tokensOrThrow(String text) {
        if (text == null) throw new IllegalArgumentException(StringInputParser.MSG_WIN_SIX_FORMAT);
        final String[] tokens = text.split(",", -1); // 빈 토큰 보존
        if (tokens.length != StringInputParser.REQUIRED_WIN_COUNT) throw new IllegalArgumentException(
                StringInputParser.MSG_WIN_SIX_FORMAT);
        return tokens;
    }

    private static String requireDigits(String s, String errorMessage) {
        if (s == null || !DIGITS_ONLY.matcher(s).matches()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return stripLeadingZeros(s);
    }

    private static void requireRange(int n, String errorMessage) {
        if (n < MIN || n > MAX) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static String stripLeadingZeros(String s) {
        return s.replaceFirst("^0+(?!$)", "");
    }

    private static int parseIntStrict(String s, String errorMessage) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static long parseLongStrict(String s) {
        try {
            return Long.parseLong(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(StringInputParser.MSG_MONEY_INVALID);
        }
    }
}
