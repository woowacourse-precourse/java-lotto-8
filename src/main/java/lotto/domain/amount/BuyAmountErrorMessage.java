package lotto.domain.amount;

import static lotto.validate.LogTag.ERROR;

public enum BuyAmountErrorMessage {

    NOT_DIVIDED_LOTTO_UNIT_PRICE("1000원 단위로 나누어 떨어지는 금액이여야 합니다.\n"),
    INVALID_LOTTO_BUY_AMOUNT("로또 구매 금액은 1000원 ~ 10만원 사이의 금액이여야 합니다.\n");

    private final String message;

    BuyAmountErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR.getTag() + message;
    }
}
