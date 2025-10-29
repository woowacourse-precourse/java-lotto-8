package lotto.exception;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.PurchaseAmount;

public enum ErrorCode {

    INVALID_LOTTO_SIZE("로또 번호는 %d개여야 합니다.".formatted(Lotto.LOTTO_NUMBER_COUNT)),
    DUPLICATE_LOTTO_NUMBER("로또 번호는 중복될 수 없습니다."),
    INVALID_LOTTO_RANGE("로또 번호는 %d부터 %d 사이의 숫자여야 합니다.".formatted(LottoNumber.MIN_NUMBER, LottoNumber.MAX_NUMBER)),
    INVALID_PURCHASE_MINIMUM("구입 금액은 %d원 이상이어야 합니다.".formatted(PurchaseAmount.LOTTO_PRICE)),
    INVALID_PURCHASE_UNIT("구입 금액은 %d원 단위여야 합니다.".formatted(PurchaseAmount.LOTTO_PRICE)),
    DUPLICATE_BONUS_NUMBER("보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    INVALID_NUMBER_FORMAT("숫자를 입력해야 합니다."),

    NOT_FOUND_RANK_DESCRIPTION("해당 순위에 대한 설명이 없습니다.");

    private static final String ERROR_PREFIX = "[ERROR] ";

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
