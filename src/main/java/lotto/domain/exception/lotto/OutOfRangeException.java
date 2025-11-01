package lotto.domain.exception.lotto;

import lotto.domain.exception.LottoException;

public class OutOfRangeException extends LottoException {
    private static final String DEFAULT_MESSAGE = "로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    public OutOfRangeException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }
}
