package lotto.domain.constant;

/**
 * 로또와 관련된 상수들
 */
public class LottoConfig {

    // LottoValidator 에서 사용
    public static final int LOTTO_SIZE = 6;
    public static final int MINIMUM_LOTTO_NUMBER = 1;
    public static final int MAXIMUM_LOTTO_NUMBER = 45;

    // Lottos 에서 사용
    public static final int LOTTO_PRICE = 1000;

    private LottoConfig() {
        throw new AssertionError("유틸리티 클래스는 인스턴스화할 수 없습니다.");
    }
}
