package lotto.util;

public final class Constants {

    private Constants() {
    }

    // 로또 게임 규칙 관련 상수
    public static final int LOTTO_PRICE = 1_000;
    public static final int LOTTO_NUMBER_COUNT = 6;
    public static final int MIN_LOTTO_NUMBER = 1;
    public static final int MAX_LOTTO_NUMBER = 45;

    // 포맷팅 관련 상수
    public static final String DELIMITER = ",";
    public static final String ERROR_PREFIX = "[ERROR] ";
}
