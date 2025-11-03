package lotto.constants;

import static lotto.constants.LottoConstants.*;

public enum ErrorMessage {
    INVALID_INPUT_NUMBER("숫자를 입력해야 합니다."),
    INVALID_PURCHACE_AMOUNT_UNIT("구입 금액은 " + LOTTO_PRICE + "원 단위여야 합니다."),
    INVALID_PURCHACE_AMOUNT_MIN("구입 금액은 " + LOTTO_PRICE + "원 이상이어야 합니다."),

    INVALID_LOTTO_SIZE("로또 번호는 " + LOTTO_NUMBER_COUNT + "개여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호에 중복된 숫자가 존재합니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호는 " + LOTTO_NUMBER_MIN + "부터" + LOTTO_NUMBER_MAX + " 사이의 숫자여야 합니다."),

    INVALID_WINNING_NUMBER_FORMAT("쉼표(,)로 구분된 숫자 6개를 입력해야 합니다."),
    DUPLICATE_BONNUS_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = ERROR_PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
