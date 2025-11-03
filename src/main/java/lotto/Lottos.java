package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Lottos {
    private final List<Lotto> lottos;
    private final static int ADD_SIZE = 1;
    private final static int ZERO = 0;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public long totalAmount(WinningNumbers winningNumbers) {
        return lottos.stream()
                .mapToLong(l -> l.amount(winningNumbers))
                .sum();
    }

    public LottoSummary summarize(WinningNumbers winningNumbers) {
        Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos) {
            Rank rank = lotto.calculateRank(winningNumbers);
            counts.merge(rank, ADD_SIZE, Integer::sum);
        }

        for (Rank r : Rank.values()) {
            counts.putIfAbsent(r, ZERO);
        }
        return new LottoSummary(counts);
    }

    @Override
    public String toString() {
        return lottos.stream()
                .map(Lotto::toString)
                .collect(Collectors.joining(System.lineSeparator()));
    }
}
