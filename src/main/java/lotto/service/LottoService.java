package lotto.service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.random.NumberGenerator;

public final class LottoService {
    private static final int PRICE_PER_TICKET = 1000;

    private final NumberGenerator generator;

    public LottoService(NumberGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> issue(int money) {
        int count = money / PRICE_PER_TICKET;
        if (count <= 0) return List.of();
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generator.generateSixUnique()))
                .collect(Collectors.toList());
    }

    public Map<Rank, Integer> evaluate(List<Lotto> tickets, WinningNumbers winning) {
        Map<Rank, Integer> stats = new EnumMap<>(Rank.class);
        for (Lotto t : tickets) {
            Rank r = rankOf(t, winning);
            stats.merge(r, 1, Integer::sum);
        }
        return stats;
    }

    public double yield(Map<Rank, Integer> stats, int purchaseAmount) {
        if (purchaseAmount <= 0) return 0.0;
        long totalPrize = 0L;
        for (Map.Entry<Rank, Integer> e : stats.entrySet()) {
            totalPrize += e.getKey().prize() * e.getValue();
        }
        return (double) totalPrize / purchaseAmount;
    }

    private Rank rankOf(Lotto ticket, WinningNumbers winning) {
        Set<Integer> winSet = new java.util.HashSet<>(winning.numbers());
        long matches = ticket.numbers().stream().filter(winSet::contains).count();
        boolean bonusMatched = ticket.numbers().contains(winning.bonus());
        return Rank.from((int) matches, bonusMatched);
    }
}


