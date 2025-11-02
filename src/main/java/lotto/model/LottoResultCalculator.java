package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResultCalculator {
    public LottoResult calculate(List<Lotto> tickets, WinningNumbers winning) {
        Map<LottoRank, Integer> rankCount = new EnumMap<>(LottoRank.class);

        for (Lotto ticket : tickets) {
            int matches = countMatches(ticket, winning.getWinningLotto());
            boolean bonusMatched = ticket.getNumbers().contains(winning.getBonusNumber());
            LottoRank rank = LottoRank.valueOf(matches, bonusMatched);
            rankCount.put(rank, rankCount.getOrDefault(rank, 0) + 1);
        }

        return new LottoResult(rankCount, tickets.size());
    }

    private int countMatches(Lotto ticket, Lotto winning) {
        return (int) ticket.getNumbers().stream()
                .filter(winning.getNumbers()::contains)
                .count();
    }
}
