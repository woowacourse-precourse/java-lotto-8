package lotto.model;

import java.util.*;

public class LottoMatch {
    private final Lotto winningLotto;
    private final int bonus;

    public LottoMatch(Lotto winningLotto, int bonus) {
        this.winningLotto = winningLotto;
        this.bonus = bonus;
    }

    public LottoResult getLottoResult(List<Lotto> lottos) {
        Map<LottoRank, Integer> rankPouch = initRankPouch();

        lottos.forEach(lotto -> {
            LottoRank rank  = judgeRank(lotto);
            rankPouch.put(rank, rankPouch.get(rank) + 1);
        });
        return new LottoResult(rankPouch);
    }


    private Set<Integer> matches(Lotto lotto) {
        Set<Integer> purchase = lotto.toSet();
        purchase.retainAll(winningLotto.toSet());
        return purchase;
    }

    private LottoRank judgeRank(Lotto lotto) {
        int matchCount = matches(lotto).size();
        boolean matchBonus = lotto.toSet().contains(bonus);
        return LottoRank.getRank(matchCount, matchBonus);
    }

    private Map<LottoRank, Integer> initRankPouch() {
        Map<LottoRank, Integer> rankPouch = new EnumMap<>(LottoRank.class);
        Arrays.stream(LottoRank.values())
              .forEach(lottoRank ->rankPouch.put(lottoRank, 0));

        return rankPouch;
    }
}
