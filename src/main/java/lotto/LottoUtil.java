package lotto;

import java.util.regex.Pattern;

public class LottoUtil {

    private static final int UNIT_PRICE = 1000;
    private static final String LOTTO_INPUT = "[^[1-45](,[1-45]){5}$]";

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("금액의 단위가 일치하지 않습니다.");
        }
    }

    public static int purchaseLotto(int amount) {
        return amount / UNIT_PRICE;
    }

    public static void validateNumberPattern(String input) {

        boolean matches = Pattern.matches(LOTTO_INPUT, input);
        if (matches == false) {
            throw new IllegalArgumentException("당첨 번호를 다시 입력해주세요.");
        }
    }
}
