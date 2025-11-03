package lotto.domain;

public record BonusNumber(
        int number
) {

    private static final int BONUS_NUMBER_COUNT = 1;

    public BonusNumber {
        validateRange(number);
    }

    private void validateRange(int number) {
        if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    String.format("보너스 번호는 %d이상 %d이하여야 합니다.", LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER));
        }
    }
}
