package lotto;

public class LottoUtil {

    private static final int UNIT_PRICE = 1000;

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("금액의 단위가 일치하지 않습니다.");
        }
    }

    public static int purchaseLotto(int amount) {
        return amount / UNIT_PRICE;
    }
}
