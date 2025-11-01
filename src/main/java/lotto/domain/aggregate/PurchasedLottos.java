package lotto.domain.aggregate;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lotto.domain.entity.Lotto;
import lotto.domain.rule.LottoRank;
import lotto.domain.vo.WinningLotto;

public class PurchasedLottos {
    private final List<Lotto> lottos;

    public PurchasedLottos(List<Lotto> lottos) {
        Objects.requireNonNull(lottos);
        this.lottos = Collections.unmodifiableList(lottos);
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
