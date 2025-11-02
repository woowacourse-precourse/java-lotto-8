package lotto.exception;

import static lotto.constant.LottoConstants.LOTTO_NUMBERS_SIZE;

public class LottoNumbersSizeException extends BaseException {
    private static final String MESSAGE = String.format("로또 번호는 %d개여야 합니다.", LOTTO_NUMBERS_SIZE);

    public LottoNumbersSizeException() {
        super(MESSAGE);
    }
}
