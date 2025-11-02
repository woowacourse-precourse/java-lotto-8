package lotto.adapter.parser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lotto.domain.model.Money;

public final class StringInputParser {
    // 도메인-독립 파싱 에러 메시지(뷰 계층에서 [ERROR] 접두사 부착)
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
        if (!isDigits(text)) {
            throw new IllegalArgumentException(MSG_MONEY_INVALID);
        }
        // 선행 0 허용 → 정상화
        long value = Long.parseLong(stripLeadingZeros(text));
        if (value <= 0 || value % 1_000 != 0) {
            throw new IllegalArgumentException(MSG_MONEY_UNIT);
        }
        return Money.of(value);
    }

    public List<Integer> parseWinningSix(String text) {
        if (text == null) {
            throw new IllegalArgumentException(MSG_WIN_SIX_FORMAT);
        }
        String[] tokens = text.split(",", -1); // 빈 토큰 보존
        if (tokens.length != 6) {
            throw new IllegalArgumentException(MSG_WIN_SIX_FORMAT);
        }
        List<Integer> result = new ArrayList<>(6);
        Set<Integer> seen = new HashSet<>();
        for (String raw : tokens) {
            String t = raw.trim();
            if (!isDigits(text)) { // 빈 토큰/문자/부호/콤마 섞임 거부
                throw new IllegalArgumentException(MSG_WIN_SIX_FORMAT);
            }
            int n = parseIntStrict(t);
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException(MSG_WIN_SIX_RANGE);
            }
            if (!seen.add(n)) { // “01”과 “1”은 동일 1로 파싱되므로 중복 처리
                throw new IllegalArgumentException(MSG_WIN_SIX_DUP);
            }
            result.add(n);
        }
        return result; // 정렬은 도메인(WinningNumbers, Lotto)에서 보장
    }

    public int parseBonus(String text, List<Integer> winningSix) {
        if (!isDigits(text)) {
            throw new IllegalArgumentException(MSG_BONUS_INVALID);
        }
        int bonus = parseIntStrict(stripLeadingZeros(text));
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException(MSG_BONUS_RANGE);
        }
        if (winningSix != null && winningSix.contains(bonus)) {
            throw new IllegalArgumentException(MSG_BONUS_DUP);
        }
        return bonus;
    }

    private static String stripLeadingZeros(String s) {
        return s.replaceFirst("^0+(?!$)", "");
    }

    private static boolean isDigits(String s) {
        return s != null && DIGITS_ONLY.matcher(s).matches();
    }

    private static int parseIntStrict(String s) {
        // s는 DIGITS_ONLY를 통과한 상태
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) { // 이론상 거의 불가하지만 방어
            throw new IllegalArgumentException("정수 파싱에 실패했습니다.");
        }
    }
}
