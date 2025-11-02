package lotto.service;

import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.GameResultDto;
import java.util.Map;
import java.util.EnumMap;
import java.util.Collections;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class LottoGameLogicService {
    private static final int INITIAL_COUNT = 0;
    private static final int ZERO_AMOUNT = 0;
    private static final int RANK_COUNT = 1;
    private static final int YIELD_SCALE = 2;
    private static final double ZERO_YIELD = 0.0;
    private static final double PERCENT = 100.0;
    private static final RoundingMode YIELD_ROUNDING = RoundingMode.HALF_UP;

    private final Map<Rank, Integer> baseRankCounts;

    public LottoGameLogicService() {
        this.baseRankCounts = createEmptyRank();
    }

    public GameResultDto calculateResult(LottoTickets tickets, WinningLotto winningLotto, int purchaseAmount) {
        Map<Rank, Integer> counts = countRanks(tickets, winningLotto);
        long totalReward = calculateTotalReward(counts);
        double yield = calculateYield(purchaseAmount, totalReward);
        return new GameResultDto(tickets, counts, totalReward, yield);
    }

    public long calculateTotalReward(Map<Rank, Integer> counts) {
        return counts.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getReward() * e.getValue())
                .sum();
    }

    public double calculateYield(long purchaseAmount, long totalReward) {
        if (purchaseAmount <= ZERO_AMOUNT) {
            return ZERO_YIELD;
        }
        return (double) totalReward / purchaseAmount * PERCENT;
    }

    private Map<Rank, Integer> countRanks(LottoTickets tickets, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(baseRankCounts);
        tickets.getTickets().forEach(lotto ->
                rankCounts.merge(winningLotto.calculateRank(lotto), RANK_COUNT, Integer::sum)
        );
        return rankCounts;
    }

    private Map<Rank, Integer> createEmptyRank() {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            counts.put(rank, INITIAL_COUNT);
        }
        return Collections.unmodifiableMap(counts);
    }
}
