package lotto.domain.exception.lotto;

import lotto.domain.exception.LottoException;

public class NumbersCountException extends LottoException {
    private static final String DEFAULT_MESSAGE = "로또 번호는 6개여야 합니다.";

    public NumbersCountException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
