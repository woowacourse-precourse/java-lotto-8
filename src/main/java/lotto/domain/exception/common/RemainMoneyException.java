package lotto.domain.exception.common;

import lotto.domain.exception.LottoException;

public class RemainMoneyException extends LottoException {
    private static final String DEFAULT_MESSAGE = "1,000원으로 나누어 떨어지지 않습니다 다시 입력해주세요";

    public RemainMoneyException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
