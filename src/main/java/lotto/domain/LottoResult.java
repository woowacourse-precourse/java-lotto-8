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
        double totalPrize = totalPrizeMoney();
        double amount = money.getAmount();

        return Math.round((totalPrize / amount) * 1000.0) / 10.0;
    }

    private long totalPrizeMoney() {
        return lottoResults.stream()
                .mapToLong(Rank::getPrizeMoney)
                .sum();
    }
}
