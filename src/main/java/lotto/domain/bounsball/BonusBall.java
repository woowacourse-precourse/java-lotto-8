package lotto.domain.bounsball;


public class BonusBall {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private final int bonusNumber;

    public BonusBall(int bonusNumber) {
        validateRange(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public int getNumber() {
        return bonusNumber;
    }

    private void validateRange(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new BonusBallError(BonusBallError.NOT_VALID_BONUS_BALL_RANGE, MIN_NUMBER, MAX_NUMBER);
        }
    }
}
