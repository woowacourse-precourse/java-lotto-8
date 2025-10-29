package lotto.domain;

import java.util.List;
import lotto.exception.ErrorMessage;

public class Lotto {
    private final List<Integer> lotto;

    public Lotto(List<Integer> lotto) {
        validate(lotto);
        this.lotto = List.copyOf(lotto);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER.getMessage());
        }
    }

    public int matchWinningNumber(Lotto winningNumbers) {
        return (int) lotto.stream()
             .filter(winningNumbers.getLotto()::contains)
             .count();
    }

    public boolean hasBonusNumber(BonusNumber bonusNumber) {
        return lotto.contains(bonusNumber.getBonusNumber());
    }

    public List<Integer> getLotto() {
        return lotto;
    }
}
