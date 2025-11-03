package lotto.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

public final class LottoGameService {
    private static final int PRICE = 1000;
    private final LottoGenerator generator = new LottoGenerator();

    public List<Lotto> buy(int amount) {
        int count = amount / PRICE;
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(generator.generate());
        }
        return list;
    }

    public Map<Rank, Integer> calculateResult(List<Lotto> tickets, WinningNumbers winning, int bonus) {
        Map<Rank, Integer> stat = new EnumMap<>(Rank.class);
        for (Lotto t : tickets) {
            int match = tMatchCount(t, winning);
            boolean bonusMatched = isBonusMatched(match, t, bonus);
            Rank rank = Rank.of(match, bonusMatched);
            if (rank != null) stat.merge(rank, 1, Integer::sum);
        }
        return stat;
    }

    private int tMatchCount(Lotto t, WinningNumbers winning) {
        int cnt = 0;
        for (int n : t.numbers()) {
            if (winning.contains(n)) cnt++;
        }
        return cnt;
    }

    private boolean isBonusMatched(int match, Lotto t, int bonus) {
        if (match != 5) return false;
        return t.contains(bonus);
    }
}
