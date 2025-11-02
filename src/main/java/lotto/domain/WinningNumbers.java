package lotto.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private final List<Integer> mains; // 6개
    private final int bonus;

    public WinningNumbers(List<Integer> mains, int bonus) {
        validate(mains, bonus);
        this.mains = new ArrayList<>(mains);
        this.bonus = bonus;
    }

    public int countMatch(List<Integer> lottoNumbers) {
        int cnt = 0;
        for (int n : lottoNumbers) {
            if (mains.contains(n)) cnt++;
        }
        return cnt;
    }

    public boolean bonusMatch(List<Integer> lottoNumbers) {
        return lottoNumbers.contains(bonus);
    }

    private void validate(List<Integer> nums, int bonus) {
        if (nums == null || nums.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        Set<Integer> set = new HashSet<>(nums);
        if (set.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복이 있으면 안 됩니다.");
        }
        for (int n : nums) {
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
            }
        }
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (set.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
