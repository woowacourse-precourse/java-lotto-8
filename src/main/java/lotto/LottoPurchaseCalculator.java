package lotto;

public class LottoPurchaseCalculator {
    private static int DIVIDE_SCALE_POINT = 1000;

    public static int calculate(int amount) {
        validateAmount(amount);
        int purchasedLottoCount = amount / DIVIDE_SCALE_POINT;
        return purchasedLottoCount;
    }

    private static void validateAmount(int amount) {
        if (amount % DIVIDE_SCALE_POINT != 0) {
            throw new IllegalArgumentException("[Error] 로또 구입 금액은 1000원 단위로 나누어 떨어져야합니다.");
        }
    }
}
