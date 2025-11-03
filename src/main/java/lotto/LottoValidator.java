package lotto;

import java.util.HashSet;
import java.util.List;

/**
 * 로또 번호의 도메인 규칙을 검증하는 클래스
 */
public class LottoValidator {

    /**
     * 로또 번호를 검증한다.
     *
     * @param numbers 검증할 로또 번호 리스트
     * @throws IllegalArgumentException 로또 번호가 유효하지 않은 경우
     */
    public void validate(List<Integer> numbers) {
        validateNumberCount(numbers);
        validateNumbersInRange(numbers);
        validateNoDuplicates(numbers);
    }

    /**
     * 보너스 번호를 검증한다.
     *
     * @param bonusNumber 보너스 번호
     * @param winningNumbers 당첨 번호 리스트
     * @throws IllegalArgumentException 보너스 번호가 유효하지 않은 경우
     */
    public void validateBonusNumber(int bonusNumber, List<Integer> winningNumbers) {
        validateNumberInRange(bonusNumber);
        validateNotInWinningNumbers(bonusNumber, winningNumbers);
    }

    private void validateNumberCount(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateNumbersInRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateNumberInRange(number);
        }
    }

    private void validateNumberInRange(int number) {
        if (number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private void validateNoDuplicates(List<Integer> numbers) {
        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private void validateNotInWinningNumbers(int bonusNumber, List<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
