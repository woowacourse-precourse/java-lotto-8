package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Statistics {
    private final Map<Rank, Integer> results;

    // 생성자를 통해 EnumMap으로 전체 Rank에 대한 Rank-당첨횟수 맵을 생성
    public Statistics(List<Lotto> userlottos, WinningLotto winningLotto) {
        this.results = new EnumMap<>(Rank.class);
        initializeResults();
        calculateStatistics(userlottos, winningLotto);
    }

    // 결과 초기화
    private void initializeResults() {
        for (Rank rank : Rank.values()) {
            results.put(rank, 0);
        }
    }

    // 당첨 Rank 확인 후 해당 Rank 당첨횟수에 +1
    private void calculateStatistics(List<Lotto> userLottos, WinningLotto winningLotto) {
        for (Lotto lotto : userLottos) {
            Rank rank = winningLotto.check(lotto);
            results.put(rank, results.get(rank) + 1);
        }
    }

    // 전체 당첨금 계산
    private long getTotalPrize() {
        return results.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue()).sum();
                // (rank의 해당 key에 할당된 prizemoney 값 * 그 rank에 매핑된 당첨횟수) 의 총합
    }

    // 수익률 계산
    public double calculateROI(int purchaseAmount) {
        long totalPrize = getTotalPrize();
        return ((double) totalPrize / purchaseAmount) * 100;
    }

    // 결과출력을 위한 결과 반환
    public Map<Rank, Integer> getResults() {
        return Map.copyOf(results); //result가 final임
    }
}
