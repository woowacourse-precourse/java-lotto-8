package lotto.domain.exception.common;

import lotto.domain.exception.LottoException;

public class MinimumMoneyException extends LottoException {
    private static final String DEFAULT_MESSAGE = "최소 주문 금액은 1,000원 이상입니다";

    public MinimumMoneyException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
