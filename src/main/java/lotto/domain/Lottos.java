package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.validator.LottoValidator;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        LottoValidator.validateLottosNotNullOrEmpty(lottos);
        this.lottos = List.copyOf(lottos);
    }

    // 발행 로또에 대해 등수 별 당첨 결과를 분석
    public Map<Rank, Integer> calculateWinningStatistics(WinningNumbers winningNumbers) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);

        this.lottos.forEach(lotto -> {
            Rank rank = winningNumbers.calculateRank(lotto);
            results.put(rank, results.getOrDefault(rank, 0) + 1);
        });

        return results;
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public int size() {
        return this.lottos.size();
    }
}
