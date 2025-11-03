package lotto.message;

public enum InputMessage {
	INPUT_PURCHASE_MESSAGE("구입금액을 입력해 주세요."),
	INPUT_WINNING_MESSAGE("당첨 번호를 입력해 주세요."),
	INPUT_BONUS_MESSAGE("보너스 번호를 입력해 주세요."),
	PURCHASE_SUCCESS("%d개를 구매했습니다.");

	private final String message;

	InputMessage(String message) {
		this.message = message;
	}
}
