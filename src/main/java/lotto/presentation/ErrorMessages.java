package lotto.presentation;

public enum ErrorMessages {
    INSUFFICIENT_AMOUNT("%d원보다 주문하신 금액이 더 적습니다."),
    NOT_MULTIPLE_OF_LOTTO_PRICE("로또의 금액은 %d원 단위여야 합니다."),
    INVALID_NUMBER_INPUT("숫자를 입력해주세요"),
    INVALID_BOUNDER_NUMBER_INPUT("보너스는 숫자로 입력해주세요"),
    INVALID_LOTTO_SIZE("%d개의 로또 번호를 입력해주세요"),
    LOTTO_NUMBER_OUT_RANGE("로또 번호는 %d부터 %d 사이의 숫자여야 합니다."),
    DUPLICATE_BONUS_NUMBER("보너스 숫자와 당첨숫자가 중복되어서는 안됩니다.");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String toMessage(Object... args) {
        return String.format(message, args);
    }
}
