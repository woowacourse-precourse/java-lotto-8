package lotto;

public class WinningLotto {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    WinningLotto(Lotto winningNumbers, int bonusNumber) {
        validateDuplication(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    static int validateBonusNumber(String input, Lotto winningNumbers) {
        int number = validateRange(input);
        validateDuplication(winningNumbers, number);
        return number;
    }

    private static void validateDuplication(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE.getMessage());
        }
    }

    private static int validateRange(String input) {
        try {
            int number = Integer.parseInt(input);
            if (number < LottoConstants.MIN_LOTTO_NUMBER || number > LottoConstants.MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException(ErrorMessage.NUMBER_OUT_OF_RANGE.getMessage());
            }
            return number;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NUMBERS_NOT_NUMERIC.getMessage());
        }
    }

    Rank calculateRank(Lotto lotto) {
        int matchCount = lotto.countMatches(winningNumbers);
        boolean hasBonus = lotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }
}
