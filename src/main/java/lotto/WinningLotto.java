package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningLotto {
	private final Set<Integer> numbers;
	private final int bonus;

	public WinningLotto(List<Integer> numbers, int bonus) {
		validate(numbers, bonus);
		this.numbers = new HashSet<>(numbers);
		this.bonus = bonus;
	}

	private void validate(List<Integer> nums, int bonus) {
		if (nums == null || nums.size() != 6)
			throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
		final Set<Integer> set = new HashSet<>(nums);
		if (set.size() != 6)
			throw new IllegalArgumentException("[ERROR] 당첨 번호 중복 불가.");
		for (int n : nums) {
			if (n < 1 || n > 45)
				throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 범위여야 합니다.");
		}
		if (bonus < 1 || bonus > 45)
			throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위여야 합니다.");
		if (set.contains(bonus))
			throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
	}

	private int matchCount(Lotto lotto) {
		int count = 0;
		for (int n : lotto.getNumbers()) {
			if (numbers.contains(n)) count++;
		}
		return count;
	}

	private boolean isBonusMatched(Lotto lotto) {
		return lotto.containsNumber(bonus);
	}

	public Rank rankOf(Lotto lotto) {
		final int match = matchCount(lotto);
		final boolean bonusMatch = isBonusMatched(lotto);
		return Rank.of(match, bonusMatch);
	}
}
