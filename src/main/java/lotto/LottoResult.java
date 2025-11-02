package lotto;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> result = new EnumMap<>(Rank.class);
    private static final int ZERO = 0;

    public LottoResult() {
        for (Rank rank : Rank.values()) {
            result.put(rank, ZERO);
        }
    }

    public void addResult(Rank rank) {
        result.put(rank, result.get(rank) + 1);
    }

    public void printResult() {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + result.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.get(Rank.FIRST) + "개");
    }

    public double calculateProfitRate(int purchaseAmount) {
        long totalReward = result.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getReward() * entry.getValue())
                .sum();

        double rate = ((double) totalReward / purchaseAmount) * 100;
        return Math.round(rate * 10) / 10.0; // 소수점 둘째 자리 반올림
    }
}
