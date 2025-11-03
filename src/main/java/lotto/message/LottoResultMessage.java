package lotto.message;

public enum LottoResultMessage {
	MATCH_3("3개 일치 (5,000원) - %d개"),
	MATCH_4("4개 일치 (50,000원) - %d개"),
	MATCH_5("5개 일치 (1,500,000원) - %d개"),
	MATCH_5_BONUS("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개"),
	MATCH_6("6개 일치 (2,000,000,000원) - %d개"),
	PROFIT_RATE("총 수익률은 %.1f%%입니다.");

	private final String message;

	LottoResultMessage(String message) {
		this.message = message;
	}

	public String format(Object... args) {
		return String.format(message, args);
	}
}
