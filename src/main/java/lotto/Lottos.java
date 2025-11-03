package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Lottos {
    private final List<Lotto> lottos;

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
            counts.merge(rank, LottoStaticNumber.ADD_WINNING.value(), Integer::sum);
        }

        for (Rank r : Rank.values()) {
            counts.putIfAbsent(r, LottoStaticNumber.ZERO.value());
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
