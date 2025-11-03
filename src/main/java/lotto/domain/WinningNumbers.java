package lotto.domain;

import lotto.Lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private static final String ERROR_PREFIX = "[ERROR]";

    // 인스턴스 변수
    private final Set<Integer> main; // 당첨 6개
    private final int bonus;         // 보너스 1개

    // 생성자
    public WinningNumbers(List<Integer> main, int bonus) {
        validateMain(main);
        validateBonus(main, bonus);
        this.main = new HashSet<>(main);
        this.bonus = bonus;
    }

    // 메서드
    public Set<Integer> numbers() {
        return Set.copyOf(main);
    }

    public int bonus() {
        return bonus;
    }

    // 매칭 로직
    public int matchCount(Lotto lotto) {
        int count = 0;
        for (int n : lottoNumbers(lotto)) {
            if (main.contains(n)) count++;
        }
        return count;
    }

    public boolean bonusMatched(Lotto lotto) {
        for (int n : lottoNumbers(lotto)) {
            if (n == bonus) return true;
        }
        return false;
    }

    private List<Integer> lottoNumbers(Lotto lotto) {
        return lotto.numbers(); // Lotto는 제공 클래스. 오름차순/불변 등은 외부에서 관리.
    }

    private void validateMain(List<Integer> numbers) {
        if (numbers == null || numbers.size() != LottoRule.LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        new Lotto(numbers); // 여기는 개수만 검증됨
    }

    private void validateBonus(List<Integer> main, int bonus) {
        if (bonus < LottoRule.MIN_NUMBER || bonus > LottoRule.MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (main.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
