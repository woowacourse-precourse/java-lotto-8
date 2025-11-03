package lotto;

import java.util.List;

public class LottoResult {
    private final Lotto lotto;
    private final Rank rank;

    public LottoResult(Lotto lotto, List<Integer> winningNumbers, int bonusNumber) {
        this.lotto = lotto;
        this.rank = calculateRank(winningNumbers, bonusNumber);
    }

    private Rank calculateRank(List<Integer> winningNumbers, int bonusNumber) {
        int matchCount = lotto.countMatches(winningNumbers);
        boolean matchBonus = lotto.containsNumber(bonusNumber);
        return Rank.valueOf(matchCount, matchBonus);
    }

    public Rank getRank() {
        return rank;
    }
}

