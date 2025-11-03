package lotto.model.exception;

import lotto.model.LottoFeature;

public enum ModelErrorMessage {
    NOT_POSITIVE_INTEGER("[ERROR] 양의 정수로만 입력해주세요."),
    NOT_DIVISIBLE_BY_LOTTO_PRICE(String.format("[ERROR] %d단위의 금액을 입력해주세요.", LottoFeature.PRICE)),
    NUMBER_COUNT_EXCEEDED(String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LottoFeature.NUMBER_COUNT)),
    NUMBER_DUPLICATED("[ERROR] 로또 번호가 중복입니다."),
    OUT_OF_LOTTO_NUMBER_RANGE(String.format("[ERROR] 로또 번호는 %d과%d사이입니다.", LottoFeature.MIN_NUMBER, LottoFeature.MAX_NUMBER)),
    BONUS_NUMBER_DUPLICATED("[ERROR] 보너스 번호와 당첨 번호가 중복입니다.");

    private final String message;

    ModelErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

