package lotto.domain.draw;

import lotto.util.ExceptionMessage;
import java.util.List;

public class WinningLotto {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = List.copyOf(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> numbers, int bonus) {
        if (numbers == null || numbers.size() != 6) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_WINNING_NUMBERS_SIZE.get());
        }
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(ExceptionMessage.BONUS_DUPLICATE.get());
        }
    }

    public Rank match(List<Integer> lottoNumbers) {
        int matchCount = (int) lottoNumbers.stream()
                .filter(winningNumbers::contains)
                .count();
        boolean bonusMatched = lottoNumbers.contains(bonusNumber);
        return Rank.of(matchCount, bonusMatched);
    }
}
