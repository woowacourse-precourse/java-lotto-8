package lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result = new EnumMap<>(Rank.class);

    public LottoResult(List<Lotto> lottos, Lotto winningLotto, int bonusNumber) {
        for (Lotto lotto : lottos) {
            int matchCount = lotto.countMatch(winningLotto);
            boolean matchBonus = lotto.contains(bonusNumber);
            Rank rank = Rank.findBy(matchCount, matchBonus);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
    }

    public Map<Rank, Integer> getResult() {
        return Collections.unmodifiableMap(result);
    }
}