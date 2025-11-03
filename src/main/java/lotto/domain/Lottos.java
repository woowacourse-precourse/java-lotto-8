package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos.stream().toList();
    }

    public int getCount() {
        return lottos.size();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoResult calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = this.lottos.stream()
                .map(winningLotto::match)
                .collect(groupingByRank());

        return new LottoResult(statistics);
    }

    private Collector<Rank, ?, Map<Rank, Integer>> groupingByRank() {
        return Collectors.groupingBy(
                Function.identity(),
                () -> new EnumMap<>(Rank.class),
                Collectors.summingInt(rank -> 1)
        );
    }
}
