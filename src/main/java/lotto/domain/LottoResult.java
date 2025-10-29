package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    // Rank(등수) → 개수(Integer)
    private final Map<Rank, Integer> rankCount = new EnumMap<>(Rank.class);

    // 로또 목록, 당첨 번호, 보너스 번호를 받아 결과를 계산
    public LottoResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        for (Rank rank : Rank.values()) {
            rankCount.put(rank, 0);
        }

        // 각 로또에 대해 당첨 결과 계산
        for (Lotto lotto : lottos) {
            int matchCount = calculateMatchCount(lotto, winningNumbers); // 일치 개수 계산
            boolean matchBonus = lotto.getNumbers().contains(bonusNumber); // 보너스 번호 일치 여부 확인
            Rank rank = Rank.valueOf(matchCount, matchBonus); // 일치 결과로 등수 결정

            // 해당 Rank의 개수를 1 증가시킴
            rankCount.put(rank, rankCount.get(rank) + 1);
        }
    }

    // 로또와 당첨 번호를 비교해 일치 개수를 계산
    private int calculateMatchCount(Lotto lotto, List<Integer> winningNumbers) {
        return (int) lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
    }

    // 등수별 당첨 개수 반환
    public Map<Rank, Integer> getRankCount() {
        return rankCount;
    }

    // 수익률 계산
    public double calculateProfitRate(int purchaseAmount) {
        long totalPrize = rankCount.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();

        return ((double) totalPrize / purchaseAmount) * 100;
    }
}
