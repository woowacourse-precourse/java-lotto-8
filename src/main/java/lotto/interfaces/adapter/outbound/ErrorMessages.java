package lotto.interfaces.adapter.outbound;

public enum ErrorMessages {
    LOTTO_NUMBERS_LENGTH_MESSAGE("로또 번호는 6개여야 합니다."),
    LOTTO_NUMBERS_DUPLICATE_MESSAGE("중복된 번호가 있습니다"),
    LOTTO_NUMBER_OUT_OF_RANGE("범위는 1 ~ 45 까지입니다"),

    PURCHASE_MONEY_MINIMUM_MESSAGE("최소 주문 금액은 1000원 이상입니다"),
    PURCHASE_MONEY_REMAIN_MESSAGE("1,000원으로 나누어 떨어지지 않습니다"),

    BONUS_NUMBER_NULL_MESSAGE("현재 보너스넘버를 설정하지 않았습니다"),
    BONUS_NUMBER_DUPLICATE_WITH_WINNING_NUMBERS_MESSAGE("현재 당첨 번호와 중복된 보너스 번호입니다");

    private String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    private static final String DEFAULT_MESSAGE = "[ERROR] ";


    public String formatObject(Object... obj) {
        return DEFAULT_MESSAGE.concat(message.formatted(obj));
    }
}
