package lotto.domain;

import java.util.List;

public class LottoResult {
    private final List<Rank> lottoResults;
    private final Money money;

    public LottoResult(List<Rank> lottoResults, Money money) {
        this.lottoResults = lottoResults;
        this.money = money;
    }

    public double calculateRateOfReturn() {
        return ((double) totalPrizeMoney() / money.getAmount()) * 100.0;
    }

    private long totalPrizeMoney () {
        return lottoResults.stream()
                .mapToLong(Rank::getPrizeMoney)
                .sum();
    }
}
