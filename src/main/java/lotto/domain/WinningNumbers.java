package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record WinningNumbers(
        List<Integer> basicNumbers,
        int bonusNumber
) {

    private static final int BASIC_NUMBER_COUNT = 6;
    private static final int BONUS_NUMBER_COUNT = 1;

    public WinningNumbers {
        validateBasicNumbers(basicNumbers);
        validateNumberRange(bonusNumber);
        validateDuplication(basicNumbers, bonusNumber);
    }

    public Rank determineRank(Lotto lotto) {
        int correctBasicCount = lotto.countSameNumber(basicNumbers);
        int correctBonusCount = lotto.countSameNumber(List.of(bonusNumber));

        return Rank.of(correctBasicCount, correctBonusCount);
    }

    private void validateBasicNumbers(List<Integer> basicNumbers) {
        validateBasicNumbersSize(basicNumbers);

        for (Integer basicNumber : basicNumbers) {
            validateNumberRange(basicNumber);
        }
    }

    private void validateBasicNumbersSize(List<Integer> numbers) {
        if (numbers.size() != BASIC_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("당첨 번호는 %d개여야 합니다.", BASIC_NUMBER_COUNT));
        }
    }

    private void validateNumberRange(int number) {
        if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    String.format("당첨 번호는 %d이상 %d이하여야 합니다.", LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER));
        }
    }

    private void validateDuplication(List<Integer> basicNumbers, int bonusNumber) {
        Set<Integer> numbers = new HashSet<>(basicNumbers);
        numbers.add(bonusNumber);

        if (numbers.size() != BASIC_NUMBER_COUNT + BONUS_NUMBER_COUNT) {
            throw new IllegalArgumentException("당첨 번호와 보너스 번호는 모두 중복되면 안됩니다.");
        }
    }

}
