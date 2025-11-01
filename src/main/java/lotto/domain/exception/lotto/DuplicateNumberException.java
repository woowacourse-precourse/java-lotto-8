package lotto.domain.exception.lotto;

import lotto.domain.exception.LottoException;

public class DuplicateNumberException extends LottoException {
    private static final String DEFAULT_MESSAGE = "중복된 번호가 있습니다 다시 입력해주세요.";

    public DuplicateNumberException(String message) {
        super(DEFAULT_MESSAGE.concat(" input=%s".formatted(message)));
    }

    public DuplicateNumberException(String winningNumber, String bonusNumber) {
        super(DEFAULT_MESSAGE.concat(" WinningNumber=%s,  BonusNumber=%s".formatted(winningNumber, bonusNumber)));

    }
}
