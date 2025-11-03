package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.dto.LottoDTO;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    public Map<Rank, Integer> calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.match(lotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }

        return statistics;
    }

    public List<LottoDTO> toDto() {
        return this.lottos.stream()
                .map(Lotto::toDto)
                .toList();
    }

    public int size() {
        return this.lottos.size();
    }
}
