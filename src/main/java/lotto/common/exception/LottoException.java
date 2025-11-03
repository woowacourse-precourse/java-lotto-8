package lotto.common.exception;

public enum LottoException {
    WRONG_NUMBER_FORMAT("올바른 숫자 형식이 아닙니다."),
    DUPLICATE_BONUS_NUMBERS("보너스 넘버에 중복된 숫자가 포함됩니다."),
    DUPLICATE_LOTTO_NUMBERS("로또 번호에 중복이 있습니다."),
    NOT_DIVISIBLE_BY_THOUSAND("구입 가격은 1000으로 나누어 떨어져야 합니다."),
    LOTO_SIZE_IS_NOT_6("로또 번호는 6개여야 합니다.");


    LottoException(String message) {
        this.exceptionMessage = message;
    }

    private final String exceptionMessage;

    public IllegalArgumentException makeException() {
        return new IllegalArgumentException(exceptionMessage);
    }
}
