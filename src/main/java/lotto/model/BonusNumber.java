package lotto.model;

import java.util.List;

import static lotto.model.LottoConstant.LOTTO_END_NUMBER;
import static lotto.model.LottoConstant.LOTTO_START_NUMBER;

public class BonusNumber {
    private final int number;

    public BonusNumber(int number, List<Integer> winningNumbers) {
        validateRange(number);
        validateDuplicate(number, winningNumbers);
        this.number = number;
    }

    private void validateRange(int number) {
        if (number < LOTTO_START_NUMBER || number > LOTTO_END_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateDuplicate(int number, List<Integer> winningNumbers) {
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int getNumber() {
        return number;
    }
}
