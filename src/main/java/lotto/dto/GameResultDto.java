package lotto.dto;

import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import java.util.Map;

public class GameResultDto {

    private final LottoTickets tickets;
    private final Map<Rank, Integer> rankCounts;
    private final long totalReward;
    private final double yield;

    public GameResultDto(LottoTickets tickets,
                         Map<Rank, Integer> rankCounts,
                         long totalReward,
                         double yield) {
        this.tickets = tickets;
        this.rankCounts = rankCounts;
        this.totalReward = totalReward;
        this.yield = yield;
    }

    public LottoTickets getTickets() {
        return tickets;
    }

    public Map<Rank, Integer> getRankCounts() {
        return rankCounts;
    }

    public long getTotalReward() {
        return totalReward;
    }

    public double getYield() {
        return yield;
    }
}
