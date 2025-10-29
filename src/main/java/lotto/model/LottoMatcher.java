package lotto.model;

import java.util.List;

public class LottoMatcher {
    private final int bonusNumber;
    private final List<Integer> winningNumbers;

    public LottoMatcher(int bonusNumber, List<Integer> winningNumbers ) {
        validateBonusNumber(bonusNumber);
        validateWinningNumbers(winningNumbers);

        this.bonusNumber = bonusNumber;
        this.winningNumbers = winningNumbers;
    }

    private void validateBonusNumber(int number) {
        // TODO: 보너스 숫자 유효성 검증
    }

    private void validateWinningNumbers(List<Integer> numbers){
        // TODO: 로또 당첨 번호 유효성 검증
    }

    public boolean isHasBonusNumber(List<Integer> numbers)  {
        return numbers.contains(bonusNumber);
    }

    public int countWinningNumber(List<Integer> numbers) {
        return (int) numbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }
}
