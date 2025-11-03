package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Judge {
    public static Rank judge(Lotto lotto, WinningNumbers winning) {
        Set<Integer> win = new HashSet<>(winning.getMain());

        int match = 0;
        List<Integer> nums = lotto.getNumbers();
        for (int n : nums) {
            if (win.contains(n)) {
                match++;
            }
        }

        boolean bonusMatched = (match == 5) && nums.contains(winning.getBonus());
        return Rank.of(match, bonusMatched);
    }
}
