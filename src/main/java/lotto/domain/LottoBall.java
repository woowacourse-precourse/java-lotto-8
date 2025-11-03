package lotto.domain;

public class LottoBall {

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private final int number;

    public LottoBall(final int number) {
        validateRange(number);
        this.number = number;
    }

    public static LottoBall of(final int amount) {
        return new LottoBall(amount);
    }

    private void validateRange(final int lottoBall) {
        if (lottoBall < MIN_LOTTO_NUMBER || lottoBall > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 공은 1~45 사이의 숫자만 가능합니다.");
        }
    }

    public int getNumber() {
        return number;
    }
}
