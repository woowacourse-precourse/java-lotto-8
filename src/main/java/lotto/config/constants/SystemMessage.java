package lotto.config.constants;

public class SystemMessage {

    private SystemMessage() {}

    public static final String ERROR_PREFIX = "[ERROR] ";

    public static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    public static final String INPUT_WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
    public static final String INPUT_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

    public static final String OUTPUT_PURCHASED_LOTTOS = "\n%d개를 구매했습니다.";
    public static final String OUTPUT_WINNING_STATISTICS = "\n당첨 통계\n---";
    public static final String OUTPUT_MATCH_3 = "3개 일치 (5,000원) - %d개";
    public static final String OUTPUT_MATCH_4 = "4개 일치 (50,000원) - %d개";
    public static final String OUTPUT_MATCH_5 = "5개 일치 (1,500,000원) - %d개";
    public static final String OUTPUT_MATCH_5_BONUS = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개";
    public static final String OUTPUT_MATCH_6 = "6개 일치 (2,000,000,000원) - %d개";
    public static final String OUTPUT_RATE_OF_RETURN = "총 수익률은 %.1f%%입니다.";
}
