package lotto.exception;

import static lotto.constant.LottoConstants.MIN_NUMBER;
import static lotto.constant.LottoConstants.MAX_NUMBER;

public class LottoNumberOutOfRangeException extends BaseException {
    private static final String MESSAGE = String.format("로또 번호는 %d부터 %d 사이의 값이여야 합니다",
            MIN_NUMBER, MAX_NUMBER);

    public LottoNumberOutOfRangeException() {
        super(MESSAGE);
    }
}
