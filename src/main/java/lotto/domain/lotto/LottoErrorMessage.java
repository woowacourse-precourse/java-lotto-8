package lotto.domain.lotto;

import static lotto.validate.LogTag.ERROR;

public enum LottoErrorMessage {

    INVALID_LOTTO_FORMAT("로또 번호는 6개여야 합니다.\n"),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호는 1 ~ 45 까지의 숫자여야 합니다.\n"),

    DUPLICATE_LOTTO_NUMBER("로또 번호는 6자리는 중복될수 없습니다.\n"),
    DUPLICATE_BONUS_NUMBER("보너스 번호는 최초 입력 6자리 번호와 중복될수 없습니다\n");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR.getTag() + message;
    }
}
