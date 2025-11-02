package lotto.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
        Set<Integer> usedNumbers = new HashSet<>();
        for (Integer number: numbers) {
            if (usedNumbers.contains(number)) {
                throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
            }
            usedNumbers.add(number);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private int getMatchedAmount(List<Integer> winningNumbers) {
        HashSet<Integer> winningSet = new HashSet<>(winningNumbers);
        int matchedAmount = 0;
        for (Integer number: numbers) {
            if (winningSet.contains(number)) {
                matchedAmount += 1;
            }
        }
        return matchedAmount;
    }

    private boolean checkBonusMatched(int bonusNumber) {
        HashSet lottoNumbers = new HashSet<>(numbers);
        if (lottoNumbers.contains(bonusNumber)) return true;
        return false;
    }

    public LottoResult getLottoResult(List<Integer> winningNumbers, int bonusNumber) {
        int matchedAmount = getMatchedAmount(winningNumbers);
        boolean isBonusMatched = checkBonusMatched(bonusNumber);

        return LottoResult.of(matchedAmount, isBonusMatched);
    }
}
