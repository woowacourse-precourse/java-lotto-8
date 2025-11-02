package lotto.service;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoGameService {

    private final Map<Rank, Integer> baseRankCounts;

    public LottoGameService() {
        this.baseRankCounts = createEmptyRankCounts();
    }

    public Map<Rank, Integer> countRanks(LottoTickets tickets, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(baseRankCounts);
        tickets.getTickets().forEach(lotto ->
                rankCounts.merge(winningLotto.calculateRank(lotto), 1, Integer::sum)
        );
        return rankCounts;
    }

    private Map<Rank, Integer> createEmptyRankCounts() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, 0);
        }
        return Collections.unmodifiableMap(counts);
    }
}
