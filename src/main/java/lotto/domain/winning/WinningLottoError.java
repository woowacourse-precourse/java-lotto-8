package lotto.domain.winning;

import lotto.base_error.BaseError;

public class WinningLottoError extends BaseError {
    public static final String LOTTO = "로또";
    public static final String BONUS_BALL = "보너스 볼";
    public static final String NULL_MESSAGE = "%s(이)가 null입니다.";
    public static final String DUPLICATE_LOTTO_AND_BONUS_NUM_MESSAGE = "로또 번호와 보너스 번호가 동일합니다.";

    public WinningLottoError(String message, Object... args) {
        super(message, args);
    }

}
