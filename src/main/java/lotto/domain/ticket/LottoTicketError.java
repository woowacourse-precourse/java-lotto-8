package lotto.domain.ticket;

import lotto.base_error.BaseError;

public class LottoTicketError extends BaseError {
    public static final String NOT_VALID_UNIT_OF_CASH_MESSAGE = "입력 금액의 단위는 %d 입니다.";

    public LottoTicketError(String message, Object... args) {
        super(message, args);
    }
}
