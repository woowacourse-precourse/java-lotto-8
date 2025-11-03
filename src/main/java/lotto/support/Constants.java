package lotto.support;

public final class Constants {
    private Constants() {}

    // 가격/크기/범위
    public static final int PRICE_PER_TICKET = 1_000;
    public static final int LOTTO_SIZE = 6;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 45;

    // 수익률 포맷
    public static final int INTERNAL_SCALE = 10; // BigDecimal 내부 계산 스케일
    public static final int OUTPUT_SCALE = 1;    // X.Y% 자리수

    // 라벨
    public static final String LABEL_PURCHASE = "구입금액을 입력해 주세요.";
    public static final String LABEL_WINNING  = "당첨 번호를 입력해 주세요.";
    public static final String LABEL_BONUS    = "보너스 번호를 입력해 주세요.";

    // 에러 접두
    public static final String ERROR_PREFIX = "[ERROR] ";
}
