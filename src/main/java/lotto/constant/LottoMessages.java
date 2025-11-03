package lotto.constant;

public final class LottoMessages {
    private static final String ERROR_TAG = "[ERROR]";
    private static final String SPACE = " ";

    private static final String MONEY_ERROR = "구입 금액은 %d원 단위로 입력해야 합니다.";

    public static String moneyError(int money) {
        return ERROR_TAG + SPACE + MONEY_ERROR.formatted(money);
    }
}
