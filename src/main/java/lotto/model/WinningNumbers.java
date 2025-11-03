package lotto.model;

import lotto.global.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class WinningNumbers {

    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers);
        this.winningNumbers = sortNumbers(winningNumbers);
        this.bonusNumber = validateBonusNumber(winningNumbers, bonusNumber);
    }

    public List<Integer> getWinningNumbers() {
        return winningNumbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        if (winningNumbers == null) {
            throw new IllegalArgumentException(ErrorMessage.of("당첨 번호 리스트가 null일 수 없습니다."));
        }
        if (winningNumbers.size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 6개가 필요합니다."));
        }
        if (winningNumbers.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호에 null이 포함될 수 없습니다."));
        }
        if (new HashSet<>(winningNumbers).size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 중복이 되면 안됩니다."));
        }

        for (int number : winningNumbers) {
            if (number < MIN || number > MAX)
                throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 1 이상 45 이하의 숫자만 가능합니다."));
        }
    }

    private int validateBonusNumber(List<Integer> winningNumbers, int bonusNumber) {
        if (bonusNumber < MIN || bonusNumber > MAX)
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호는 1이상 45이하의 숫자만 가능합니다."));

        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.of("로또 번호와 보너스 번호는 중복이 되면 안됩니다."));
        }

        return bonusNumber;
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }
}
