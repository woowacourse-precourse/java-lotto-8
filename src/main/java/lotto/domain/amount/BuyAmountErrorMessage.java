package lotto.domain.amount;

import static lotto.LogTag.ERROR;

public enum BuyAmountErrorMessage {

    NOT_DIVIDED_LOTTO_UNIT_PRICE("1000원 단위로 나누어 떨어지는 금액이여야 합니다."),
    LOTTO_BUY_AMOUNT_OVER("로또 구매 금액은 10만원 초과할수 없습니다."),
    LOTTO_BUY_AMOUNT_UNDER("로또 구매 금액은 1000원 미만일수 없습니다.");

    private final String message;

    BuyAmountErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR.getTag() + message;
    }
}
