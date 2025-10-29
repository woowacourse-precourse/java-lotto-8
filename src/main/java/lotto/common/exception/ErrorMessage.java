package lotto.common.exception;

public enum ErrorMessage {

    INVALID_NUMBER("숫자가 아닙니다."),
    INVALID_LOTTO_NUMBER("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    INVALID_LOTTO_NUMBER_COUNT("로또 번호 갯수가 올바르지 않습니다."),
    INSUFFICIENT_MONEY("구입 금액이 1,000원보다 작을 수 없습니다."),
    INVALID_MONEY_UNIT("구입 금액은 1,000원 단위만 가능합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호가 중복될 수 없습니다."),
    DUPLICATE_WINNING_NUMBER_AND_BONUS_NUMBER("당첨 번호와 보너스 번호가 중복됩니다."),
    ;

    private final String value;

    ErrorMessage(final String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
