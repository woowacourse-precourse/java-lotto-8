package lotto.domain;

import java.util.EnumMap;
import java.util.List;

public class PurchasedLottos {

    private final List<Lotto> lottos;

    public PurchasedLottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return lottos; // 이미 불변
    }

    public int size() {
        return lottos.size();
    }

    public LottosStatistic calculateStatistic(WinningLotto winningLotto) {
        EnumMap<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        lottos.stream()
                .map(winningLotto::match)
                .map(Rank::valueOf)
                .forEach(rank -> rankCounts.put(rank, rankCounts.getOrDefault(rank, 0) + 1));
        return new LottosStatistic(rankCounts);
    }
}
