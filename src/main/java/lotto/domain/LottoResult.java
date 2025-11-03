package lotto.domain;

import java.util.Collections;
import java.util.List;

public class LottoResult {
    private final List<LottoRank> lottoRanks;

    private LottoResult(List<LottoRank> lottoRanks) {
        this.lottoRanks = lottoRanks;
    }

    public static LottoResult evaluate(Lottos lottos, Lotto winningNumbers, LottoNumber bonusNumber) {
        return new LottoResult(lottos.evaluateRank(winningNumbers, bonusNumber));
    }

    public static LottoResult of(List<LottoRank> ranks) {
        return new LottoResult(ranks);
    }

    public long totalPrize() {
        long totalPrize = 0;
        for (LottoRank lottoRank : lottoRanks) {
            totalPrize += lottoRank.getPrize();
        }
        return totalPrize;
    }

    public double profitRate(Money money) {
        Money totalMoney = Money.from(totalPrize());
        return totalMoney.rate(money);
    }

    public int countRank(LottoRank rank) {
        return Collections.frequency(lottoRanks, rank);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (LottoRank rank : LottoRank.values()) {
            if (rank == LottoRank.NO_PRIZE) {
                continue;
            }
            int count = countRank(rank);
            stringBuilder.append(rank.toString())
                    .append(count)
                    .append("개\n");
        }
        if (!stringBuilder.isEmpty()) {
            stringBuilder.setLength(stringBuilder.length() - 1);
        }
        return stringBuilder.toString();
    }
}
