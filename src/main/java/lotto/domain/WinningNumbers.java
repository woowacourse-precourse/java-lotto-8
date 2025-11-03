package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import lotto.Lotto;
import lotto.util.Numbers;

public final class WinningNumbers {
    private final Set<Integer> mains; // size=6
    private final int bonus;

    public WinningNumbers(List<Integer> mainNumbers, int bonusNumber) {
        if (mainNumbers == null) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복 없이 6개여야 합니다.");
        }
        List<Integer> sorted = new ArrayList<>(mainNumbers);
        Collections.sort(sorted);
        if (sorted.size() != 6 || !Numbers.inRangeAll(sorted, 1, 45) || Numbers.hasDuplicateSorted(sorted)) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복 없이 6개여야 합니다.");
        }
        if (!Numbers.inRange(bonusNumber, 1, 45)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (sorted.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        this.mains = java.util.Collections.unmodifiableSet(new LinkedHashSet<>(sorted));
        this.bonus = bonusNumber;
    }

    public int matchedCount(Lotto ticket) {
        int count = 0;
        for (int n : ticket.getNumbers()) {
            if (mains.contains(n)) count++;
        }
        return count;
    }

    public boolean bonusMatched(Lotto ticket) {
        for (int n : ticket.getNumbers()) {
            if (n == bonus) return true;
        }
        return false;
    }
}
