package lotto;

import static lotto.LottoConstants.LOTTO_MAX_NUMBER;
import static lotto.LottoConstants.LOTTO_MIN_NUMBER;
import static lotto.LottoConstants.LOTTO_NUMBER_COUNT;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Round {
    private final Set<Integer> winningNumbers;
    private final int bonusNumber;

    private Round(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers);
        this.winningNumbers = new HashSet<>(winningNumbers);
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public static Round makeRound(List<Integer> winningNumbers, int bonusNumber) {
        return new Round(winningNumbers, bonusNumber);
    }

    public static Round makeRound(String winningNumbersString, String bonusNumberString) {
        List<Integer> winningNumbers;
        int bonusNumber;
        try {
            winningNumbers = Arrays.stream(winningNumbersString.split(","))
                    .map(number -> Integer.valueOf(number.trim()))
                    .toList();
            bonusNumber = Integer.parseInt(bonusNumberString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 당첨 번호 또는 보너스 번호 입력입니다.");
        }
        return makeRound(winningNumbers, bonusNumber);
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        if (winningNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("[ERROR] 당첨 번호는 %d개여야 합니다.", LOTTO_NUMBER_COUNT));
        }
        if (winningNumbers.size() != new HashSet<>(winningNumbers).size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        winningNumbers.forEach(integer -> {
                    if (integer < LOTTO_MIN_NUMBER || integer > LOTTO_MAX_NUMBER) {
                        throw new IllegalArgumentException(
                                String.format("[ERROR] 당첨 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
                    }
                }
        );
    }

    private void validateBonusNumber(int bonusNumber) {
        if (this.winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        if (bonusNumber < LOTTO_MIN_NUMBER || bonusNumber > LOTTO_MAX_NUMBER) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 보너스 번호는 %d부터 %d 사이의 숫자여야 합니다.", LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
        }
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public Set<Integer> getWinningNumbers() {
        return winningNumbers;
    }
}
