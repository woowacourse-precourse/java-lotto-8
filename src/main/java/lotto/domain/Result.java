package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Result {
    private final Map<Rank, Integer> rankCount = new EnumMap<>(Rank.class);
    private int purchaseAmount; // 총 구매 금액

    public Result() {
        for (Rank rank : Rank.values()) {
            rankCount.put(rank, 0);
        }
    }

    // 구매금액 설정
    public void setPurchaseAmount(int purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public int getPurchaseAmount() {
        return purchaseAmount;
    }

    // 로또 리스트와 당첨 번호로 등수별 개수 계산
    public void calculate(List<Lotto> lottos, WinningLotto winningLotto) {
        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.checkRank(lotto);
            rankCount.put(rank, rankCount.get(rank) + 1);
        }
    }

    // 특정 등수 개수 반환
    public int getRankCount(Rank rank) {
        return rankCount.get(rank);
    }

    // 등수별 개수 증가 (테스트용)
    public void increment(Rank rank) {
        rankCount.put(rank, rankCount.get(rank) + 1);
    }

    // 총 당첨 금액
    public long getTotalPrize() {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += (long) rank.getPrize() * getRankCount(rank);
        }
        return totalPrize;
    }

    // 수익률 계산
    public double calculateYield() {
        if (purchaseAmount == 0) return 0;
        return ((double) getTotalPrize() / purchaseAmount) * 100;
    }
}
