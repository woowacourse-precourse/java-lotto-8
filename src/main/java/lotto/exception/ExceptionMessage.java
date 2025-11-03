package lotto.exception;


import lotto.domain.Lotto;
import lotto.domain.LottoStore;

public enum ExceptionMessage {

    BLANK_INPUT("값을 입력하지 않으셨습니다."),
    NOT_NUMBER("정수만 입력 가능합니다."),
    INVALID_LOTTO_SIZE("로또 번호는 %d개여야 합니다.".formatted(Lotto.LOTTO_NUMBER_SIZE)),
    NUMBER_OUT_OF_RANGE("로또 번호는 %d부터 %d 사이여야 합니다.".formatted(Lotto.MIN_NUMBER, Lotto.MAX_NUMBER)),
    DUPLICATED_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),
    WRONG_PURCHASE_AMOUNT_UNIT("%d원 단위로 구매 가능합니다.".formatted(LottoStore.LOTTO_PRICE)),
    PURCHASE_AMOUNT_OUT_OF_RANGE("구입 가능 범위를 벗어났습니다."),
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
