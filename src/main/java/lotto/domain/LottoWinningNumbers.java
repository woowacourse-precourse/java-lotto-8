package lotto.domain;

import java.util.*;

public class LottoWinningNumbers {
    private final Set<Integer> numbers;
    private final int bonusNumber;

    public LottoWinningNumbers(List<Integer> winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.numbers = new HashSet<>(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers == null || winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 6개의 당첨 번호를 입력해야 합니다.");
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < winningNumbers.size(); i++) {
            int n = winningNumbers.get(i);
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이이어야 합니다.");
            }
            if (!set.add(n)) {
                throw new IllegalArgumentException("[ERROR] 중복된 당첨 번호가 입력되었습니다.");
            }
        }
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이이어야 합니다.");
        }
        if (set.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int countMatch(Lotto lotto) {
        int cnt = 0;
        List<Integer> pick = lotto.getNumbers();
        for (int i = 0; i < pick.size(); i++) {
            if (numbers.contains(pick.get(i))) cnt++;
        }
        return cnt;
    }

    public boolean isBonusMatch(Lotto lotto) {
        List<Integer> pick = lotto.getNumbers();
        for (int i = 0; i < pick.size(); i++) {
            if (pick.get(i) == bonusNumber) return true;
        }
        return false;
    }

    public Set<Integer> getNumbers() {
        return new HashSet<>(numbers);
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}