package lotto.domain;

import java.util.List;
import lotto.exception.ErrorMessage;

public class Lotto {

    private final static int LOTTO_NUMBER_COUNT = 6;
    private final List<Integer> lotto;

    public Lotto(List<Integer> lotto) {
        validate(lotto);
        this.lotto = lotto.stream()
                          .sorted()
                          .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(
                ErrorMessage.INVALID_LOTTO_NUMBER_COUNT.getMessage());
        }

        if (numbers.stream().distinct().count() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public int matchWinningNumber(Lotto winningNumbers) {
        return (int) lotto.stream()
                          .filter(winningNumbers.getLotto()::contains)
                          .count();
    }

    public boolean matchBonusNumber(BonusNumber bonusNumber) {
        return lotto.contains(bonusNumber.getBonusNumber());
    }

    public List<Integer> getLotto() {
        return lotto;
    }
}
