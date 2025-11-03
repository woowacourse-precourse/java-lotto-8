package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        if (lottos == null) {
            throw new IllegalArgumentException("[ERROR] Lottos 클래스의 목록은 null 일 수 없습니다");
        }
        this.lottos = List.copyOf(lottos);
    }

    public Map<Rank, Integer> checkResults(WinningLotto winningLotto) {
        EnumMap<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);

        initializeRankCounts(rankCounts);
        aggregateRanks(winningLotto, rankCounts);

        return rankCounts;
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    private void initializeRankCounts(EnumMap<Rank, Integer> rankCounts) {
        for (Rank value : Rank.values()) {
            rankCounts.put(value, 0);
        }
    }

    private void aggregateRanks(WinningLotto winningLotto, EnumMap<Rank, Integer> rankCounts) {
        for (Lotto userLotto : lottos) {
            Rank rank = winningLotto.checkWinning(userLotto);

            rankCounts.merge(rank, 1, Integer::sum);
        }
    }
}
