package lotto.domain;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.port.NumberGenerator;

public class PurchasedLottos {
    private final List<Lotto> lottos;

    public PurchasedLottos(List<Lotto> lottos) {
        Objects.requireNonNull(lottos);
        this.lottos = Collections.unmodifiableList(lottos);
    }

    public static PurchasedLottos buy(int count, NumberGenerator generator) {
        List<Lotto> created = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generator.generate()))
                .collect(Collectors.toList());

        return new PurchasedLottos(created);
    }

    public int size() {
        return lottos.size();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public Map<LottoRank, Integer> countRanks(WinningLotto winningLotto) {
        Map<LottoRank, Integer> counts = createEmptyCounts();

        for (Lotto lotto : lottos) {
            LottoRank rank = rankOf(lotto, winningLotto);
            counts.put(rank, counts.get(rank) + 1);
        }

        return counts;
    }

    private Map<LottoRank, Integer> createEmptyCounts() {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            counts.put(rank, 0);
        }
        return counts;
    }

    private LottoRank rankOf(Lotto lotto, WinningLotto winningLotto) {
        int matched = winningLotto.matchCount(lotto);
        boolean bonus = winningLotto.isBonusMatched(lotto);
        return LottoRank.valueOf(matched, bonus);
    }
}
