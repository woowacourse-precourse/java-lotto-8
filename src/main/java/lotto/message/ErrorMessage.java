package lotto.message;

public enum ErrorMessage {
	ENTERED_NON_NUMERIC_VALUE("[ERROR] 숫자가 아닌 값이 포함되어 있습니다"),
	NEGATIVE_NUMBER_NOT_ALLOWED("[ERROR] 음수는 입력할 수 없습니다"),
	PURCHASE_IS_LESS_THAN_1000("[ERROR] 로또 구입 금액이 1,000원 미만으로 입력할 수 없습니다"),
	IF_PURCHASE_IS_ZERO("[ERROR] 아무 로또를 사지않았습니다"),
	IF_ENTER_AN_AMOUNT_OTHER_THAN_1000("[ERROR] 1,000원 단위가 아닌 금액은 입력할 수 없습니다"),
	INVALID_DELIMITER("[ERROR] 공백 포함되었거나 구분자가 잘못되었습니다"),
	IF_GOAL_NUMBER_IS_EMPTY("[ERROR] 당첨 번호를 입력하지 않았습니다"),
	OUT_OF_RANGE_NUMBER("[ERROR] 번호는 1부터 45 사이여야 합니다"),
	DUPLICATE_NUMBER("[ERROR] 당첨 번호에 중복된 숫자가 있습니다"),
	BONUS_DUPLICATE_WITH_GOAL("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다"),
	MORE_TEHN_SIX("[ERROR] 당첨 번호는 6개여야 합니다");

	private final String message;

	ErrorMessage(String message) {
		this.message = message;
	}

	// 메시지 가져오는 getter 추가
	public String getMessage() {
		return message;
	}

	@Override
	public String toString() {
		return message;
	}
}
