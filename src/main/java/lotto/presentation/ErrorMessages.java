package lotto.presentation;

public enum ErrorMessages {
    INSUFFICIENT_AMOUNT("%d원보다 주문하신 금액이 더 적습니다."),
    NOT_MULTIPLE_OF_LOTTO_PRICE("로또의 금액은 %d원 단위여야 합니다."),
    INVALID_NUMBER_INPUT("숫자를 입력해주세요");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String toMessage(Object... args) {
        return String.format(message, args);
    }
}
