package lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final List<Lotto> lottos;

    Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }

    public LottoStatistics calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.calculateRank(lotto);
            results.put(rank, results.get(rank) + 1);
        }

        return new LottoStatistics(results);
    }
}
