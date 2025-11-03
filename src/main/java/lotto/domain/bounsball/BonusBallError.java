package lotto.domain.bounsball;

import lotto.base_error.BaseError;

public class BonusBallError extends BaseError {
    public static final String NOT_VALID_BONUS_BALL_RANGE = "보너스 볼의 번호의 범위는 %d에서 %d입니다.";

    public BonusBallError(String message, Object... args) {
        super(message, args);
    }
}
