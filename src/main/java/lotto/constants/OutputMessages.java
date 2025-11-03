package lotto.constants;

public class OutputMessages {
  public static final String REQUEST_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
  public static final String REQUEST_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
  public static final String REQUEST_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
  public static final String PURCHASED_COUNT_FORMAT = "%d개를 구매했습니다.";
  public static final String STATISTICS_HEADER = "당첨 통계";
  public static final String STATISTICS_DIVIDER = "---";
  public static final String MATCH_WITH_BONUS_FORMAT = "5개 일치, 보너스 볼 일치 (%,d원) - %d개";
  public static final String MATCH_FORMAT = "%d개 일치 (%,d원) - %d개";
  public static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

  private OutputMessages() {
  }
}
