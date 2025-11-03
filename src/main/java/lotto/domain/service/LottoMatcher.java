package lotto.domain.service;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.domain.model.Rank;
import lotto.domain.model.WinningNumbers;

public final class LottoMatcher {

    public Rank judgeRank(Lotto ticket, WinningNumbers winning) {
        List<Integer> t = ticket.numbers();
        List<Integer> w = winning.numbersView();
        int matchCount = countMatchesSorted(t, w);
        boolean bonusMatch = t.contains(winning.bonus());
        return Rank.from(matchCount, bonusMatch);
    }

    public Map<Rank, Integer> tally(Lottos tickets, WinningNumbers winning) {
        EnumMap<Rank, Integer> counts = zeroedCounts();
        for (Lotto t : tickets.view()) {
            Rank r = judgeRank(t, winning);
            counts.merge(r, 1, Integer::sum);
        }
        return counts;
    }

    private int countMatchesSorted(List<Integer> a, List<Integer> b) {
        int i = 0, j = 0, cnt = 0;
        while (i < a.size() && j < b.size()) {
            int x = a.get(i), y = b.get(j);
            if (x == y) {
                cnt++;
                i++;
                j++;
                continue;
            }
            if (x < y) {
                i++;
                continue;
            }
            j++;
        }
        return cnt;
    }

    private EnumMap<Rank, Integer> zeroedCounts() {
        return Arrays.stream(Rank.values())
                .collect(Collectors.toMap(r -> r, r -> 0, (a, b) -> a, () -> new EnumMap<>(Rank.class)));
    }
}
