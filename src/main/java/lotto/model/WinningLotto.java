package lotto.model;

import lotto.error.ErrorMessages;
import lotto.util.LottoConstants;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WinningLotto {
    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers);
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = List.copyOf(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    private void validateWinningNumbers(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.SIZE) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
        }
        if (new HashSet<>(numbers).size() != LottoConstants.SIZE) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE_LOTTO_NUMBER);
        }
        boolean outOfRange = numbers.stream().anyMatch(
                n -> n < LottoConstants.MIN || n > LottoConstants.MAX
        );
        if (outOfRange) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
    }

    private void validateBonusNumber(List<Integer> winningNumbers, int bonus) {
        if (bonus < LottoConstants.MIN || bonus > LottoConstants.MAX) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE_BONUS_NUMBER);
        }
    }

    public List<Integer> getWinningNumbers() { return winningNumbers; }
    public int getBonusNumber() { return bonusNumber; }

    public LottoRank rankOf(Lotto ticket) {
        int match = countMatches(ticket.getNumbers(), winningNumbers);
        if (match == 6) return LottoRank.FIRST;
        if (match == 5 && ticket.contains(bonusNumber)) return LottoRank.SECOND;
        if (match == 5) return LottoRank.THIRD;
        if (match == 4) return LottoRank.FOURTH;
        if (match == 3) return LottoRank.FIFTH;
        return LottoRank.NONE;
    }

    private int countMatches(List<Integer> a, List<Integer> b) {
        Set<Integer> set = new HashSet<>(b);
        int cnt = 0;
        for (int n : a) if (set.contains(n)) cnt++;
        return cnt;
    }
}
