package lotto.model;

public class ProfitRateCalculator {
    public static double calculateProfitRate(LottoStatistics stats, int purchaseAmount) {
        int totalPrize = 0;

        totalPrize += stats.getThird() * 5000;
        totalPrize += stats.getFourth() * 50000;
        totalPrize += stats.getFifth() * 1500000;
        totalPrize += stats.getFifthBonus() * 30000000;
        totalPrize += stats.getSixth() * 2000000000;

        if (purchaseAmount == 0) return 0;
        double rate = ((double) totalPrize / purchaseAmount) * 100;
        return Math.round(rate * 10) / 10.0;  // 소수점 1자리 반올림
    }
}
