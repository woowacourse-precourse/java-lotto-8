package lotto.constants;

public class ErrorMessages {
  public static final String EMPTY_INPUT = "[ERROR] 빈 값을 입력할 수 없습니다.";
  public static final String INVALID_NUMBER = "[ERROR] 숫자를 입력해 주세요.";
  public static final String INVALID_LOTTO_SIZE = "[ERROR] 로또 번호는 6개여야 합니다.";
  public static final String DUPLICATE_LOTTO_NUMBERS = "[ERROR] 로또 번호는 중복되지 않아야 합니다.";
  public static final String INVALID_PURCHASE_AMOUNT_RANGE = "[ERROR] 로또 구입 금액은 1,000원 이상 20,000원 이하여야 합니다.";
  public static final String INVALID_PURCHASE_AMOUNT_UNIT = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
  public static final String DUPLICATE_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
  public static final String INVALID_BONUS_NUMBER_RANGE = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
  public static final String INVALID_MATCH_COUNT_RANGE = "[ERROR] 일치 개수는 0~6 사이여야 합니다.";
  public static final String INVALID_STATISTICS_AMOUNT_RANGE = "[ERROR] 구입 금액은 1,000원 이상 20,000원 이하여야 합니다.";
  public static final String INVALID_STATISTICS_AMOUNT_UNIT = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";

  private ErrorMessages() {
  }
}
