package lotto.domain.lotto;

import lotto.base_error.BaseError;

public class LottoError extends BaseError {
    public static final String NOT_VALID_LOTTO_SIZE_MESSAGE= "로또 번호는 %d개여야 합니다.";
    public static final String DUPLICATE_LOTTO_NUM_MESSAGE = "로또 번호는 중복되어선 안됩니다.";
    public static final String NOT_VALID_LOTTO_RANGE = "로또 번호의 범위는 %d에서 %d입니다.";

    public LottoError(String message, Object... args) {
        super(message, args);
    }
}
