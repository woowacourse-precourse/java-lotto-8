package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * [기능 목록 3-1, 3-2, 3-3]
 * 당첨 번호와 보너스 번호 정보를 관리하고, 로또 1장의 등수 판정
 */
public class WinningLotto {

    private final Set<Integer> winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        this.winningNumbers = new HashSet<>(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    // [기능 3-1] 로또 1장의 일치 개수 계산
    public int countMatches(Lotto lotto) {
        return (int) lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
    }

    // [기능 3-2] 보너스 번호 일치 여부 확인
    public boolean hasBonus(Lotto lotto) {
        return lotto.getNumbers().contains(bonusNumber);
    }

    // [기능 3-3] 등수 판정
    public Rank getRank(Lotto lotto) {
        int matchCount = countMatches(lotto);
        boolean bonusMatch = hasBonus(lotto);
        return Rank.valueOf(matchCount, bonusMatch);
    }
}
