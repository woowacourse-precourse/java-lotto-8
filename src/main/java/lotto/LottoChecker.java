package lotto;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoChecker {
    private final WinningLotto winningLotto;

    public LottoChecker(WinningLotto winningLotto) {
        this.winningLotto = winningLotto;
    }

    public List<MatchResult> checker(List<Lotto> purchasedLottos) {
        return purchasedLottos.stream()
                .map(winningLotto::matchBonusNumber)
                .toList();
    }

    public LottoStatistics calculateStatistics(List<Lotto> purchasedLottos) {
        Map<Prize, Long> counted = checker(purchasedLottos).stream()
                .map(MatchResult::toPrize)
                .collect(Collectors.groupingBy(
                        prize -> prize,
                        Collectors.counting()
                ));

        Map<Prize, Integer> statistics = new EnumMap<>(Prize.class);
        for (Prize prize : Prize.values()) {
            statistics.put(prize, counted.getOrDefault(prize, 0L).intValue());
        }

        return new LottoStatistics(statistics);
    }
}
