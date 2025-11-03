package lotto.domain.exception.common;

import lotto.domain.exception.LottoException;

import java.math.BigDecimal;

public class PurChaseLimitException extends LottoException {
    private static final String DEFAULT_MESSAGE = "1인 최대 구매 한도는 100,000만원 이하입니다";
    public PurChaseLimitException(BigDecimal money) {
        super(DEFAULT_MESSAGE.concat(" input=%d".formatted(money.longValue())));
    }
}
