package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.Lotto;

public class WinningNumbers {
  private static final int WINNING_NUMBER_COUNT = 6;
  private static final int MIN_NUMBER = 1;
  private static final int MAX_NUMBER = 45;

  private final List<Integer> numbers;
  private final int bonusNumber;

  public WinningNumbers(List<Integer> numbers, int bonusNumber) {
    validate(numbers, bonusNumber);
    this.numbers = numbers;
    this.bonusNumber = bonusNumber;
  }

  private void validate(List<Integer> numbers, int bonusNumber) {
    validateWinningNumbers(numbers);
    validateBonusNumber(bonusNumber);
    validateDuplicateWithBonus(numbers, bonusNumber);
  }

  private void validateWinningNumbers(List<Integer> numbers) {
    validateSize(numbers);
    validateRange(numbers);
    validateDuplicate(numbers);
  }

  private void validateSize(List<Integer> numbers) {
    if (numbers.size() != WINNING_NUMBER_COUNT) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
    }
  }

  private void validateRange(List<Integer> numbers) {
    for (int number : numbers) {
      if (number < MIN_NUMBER || number > MAX_NUMBER) {
        throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
      }
    }
  }

  private void validateDuplicate(List<Integer> numbers) {
    Set<Integer> uniqueNumbers = new HashSet<>(numbers);
    if (uniqueNumbers.size() != numbers.size()) {
      throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
    }
  }

  private void validateBonusNumber(int bonusNumber) {
    if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }
  }

  private void validateDuplicateWithBonus(List<Integer> numbers, int bonusNumber) {
    if (numbers.contains(bonusNumber)) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
  }

  public Rank match(Lotto lotto) {
    int matchCount = countMatch(lotto);
    boolean hasBonus = hasBonus(lotto);
    return Rank.valueOf(matchCount, hasBonus);
  }

  private int countMatch(Lotto lotto) {
    return lotto.countMatch(numbers);
  }

  private boolean hasBonus(Lotto lotto) {
    return lotto.contains(bonusNumber);
  }
}