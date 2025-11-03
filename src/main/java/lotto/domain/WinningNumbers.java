package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    // 상수
    private static final String ERR_BONUS_DUP = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    // 멤버 변수
    private final Set<Integer> mainNumbers;
    private final int bonus;

    // 생성자
    public WinningNumbers(List<Integer> mainNumbers, int bonus) {
        this.mainNumbers = toSetValidated(mainNumbers);
        validateBonus(bonus, this.mainNumbers);
        this.bonus = bonus;
    }

    // 메서드
    private Set<Integer> toSetValidated(List<Integer> numbers) {
        Lotto dummy = new Lotto(numbers); // 재검증(범위/중복/개수)
        return new HashSet<>(dummy.numbers());
    }

    private void validateBonus(int bonus, Set<Integer> main) {
        if (bonus < Lotto.MIN_NUMBER || bonus > Lotto.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (main.contains(bonus)) {
            throw new IllegalArgumentException(ERR_BONUS_DUP);
        }
    }

    public Set<Integer> main() {
        return new HashSet<>(mainNumbers);
    }

    public int bonus() {
        return bonus;
    }

    public Rank rankOf(Lotto lotto) {
        int match = lotto.countMatch(mainNumbers);
        boolean bonusMatched = match == Rank.BONUS_MATCH_COUNT && lotto.numbers().contains(bonus);
        return Rank.of(match, bonusMatched);
    }
}
