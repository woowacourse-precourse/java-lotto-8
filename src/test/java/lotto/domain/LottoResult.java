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
        long totalPrizeMoney = lottoResults.stream().mapToLong(Rank::getPrizeMoney).sum();
        int earlyAmount = money.getAmount();

        return ((double) totalPrizeMoney / earlyAmount) * 100.0;
    }
}
