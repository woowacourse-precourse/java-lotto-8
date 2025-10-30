package lotto.common.exception;

public enum ErrorMessage {

    // 입력 예외 (view.InputView)
    INVALID_PURCHASE_AMOUNT_FORMAT("[ERROR] 구입 금액은 숫자여야 합니다."),
    NEGATIVE_OR_ZERO_PURCHASE_AMOUNT("[ERROR] 구입 금액은 0 이하일 수 없습니다."),
    INVALID_PURCHASE_UNIT("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_WINNING_NUMBER_COUNT("[ERROR] 당첨 번호는 6개여야 합니다."),
    INVALID_WINNING_NUMBER_FORMAT("[ERROR] 당첨 번호는 숫자만 입력할 수 있습니다."),
    INVALID_BONUS_NUMBER_FORMAT("[ERROR] 보너스 번호는 숫자여야 합니다."),
    BONUS_NUMBER_OUT_OF_RANGE("[ERROR] 보너스 번호는 1~45 범위까지만 허용됩니다."),

    // 로또 예외 (model.Lotto)
    NULL_LOTTO_NUMBERS("[ERROR] 로또 번호 리스트가 null일 수 없습니다."),
    INVALID_LOTTO_SIZE("[ERROR] 로또 번호는 6개여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("[ERROR] 로또 번호는 중복될 수 없습니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("[ERROR] 로또 번호는 1~45 범위까지만 허용됩니다."),

    // 구매 목록 예외 (model.PurchasedLottos)
    EMPTY_PURCHASED_LIST("[ERROR] 구매한 로또 목록이 비어 있습니다."),

    // 당첨 로또 예외 (model.WinLotto)
    BONUS_DUPLICATED_WITH_WINNING_NUMBER("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),

    // 금액 예외 (model.Money)
    INVALID_MONEY_AMOUNT("[ERROR] 금액은 0보다 커야 합니다."),
    INVALID_MONEY_UNIT("[ERROR] 금액은 1,000원 단위여야 합니다."),

    // 서비스 예외 (service.LottoService)
    DIVIDE_BY_ZERO_IN_PROFIT_CALCULATION("[ERROR] 수익률 계산 중 0으로 나눌 수 없습니다."),

    // 공통 예외 (common.exception)
    MISSING_ERROR_PREFIX("[ERROR] 예외 메시지는 [ERROR] 접두사를 포함해야 합니다."),
    MISSING_RETRY_LOOP("[ERROR] 잘못된 입력 시 재입력 루프가 구현되어야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}