package lotto.service;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lotto.domain.Lotto;
import lotto.domain.Rank;

// 비즈니스 로직 처리

public class LottoService {
    private static final int PRICE = 1000;

    // 1) 금액 → 장수 (비즈니스 검증)
    public int purchaseCount(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 이상 양수여야 합니다.");
        }
        if (amount % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
        return (int) (amount / PRICE);
    }

    // 2) 등수 집계 (당첨번호 6개 + 보너스 기준으로 tickets를 Rank별 개수로 집계)
    // 반환: Rank -> 개수
    public Map<Rank, Integer> tallyRanks(List<Lotto> tickets, List<Integer> winning, int bonus) {
        Map<Rank, Integer> counts = initRankMap();
        Set<Integer> winSet = new HashSet<>(winning);

        for (Lotto t : tickets) {
            Rank rank = getRankForTicket(t, winSet, bonus);
            if (rank != Rank.NONE) {
                counts.put(rank, counts.get(rank) + 1);
            }
        }
        return counts;
    }

    // 3) 총 상금 계산 (집계 결과 → 상금 합)
    public long totalPrize(Map<Rank, Integer> counts) {
        long sum = 0L;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            sum += (long) e.getKey().prize() * e.getValue();
        }
        return sum;
    }

    // 4) 수익률 문자열 계산 (예: "62.5%")
    public String yieldPercent(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0)
            return "0.0%";
        // 소수 첫째 자리 반올림
        double rate = (double) totalPrize / (double) purchaseAmount * 100.0;
        double rounded = Math.round(rate * 10.0) / 10.0;
        // 소수 한 자리 고정 출력
        return String.format("%.1f%%", rounded);
    }

    // 로또 한 장에 대한 등수 판정
    private Rank getRankForTicket(Lotto ticket, Set<Integer> winSet, int bonus) {
        int match = countMatches(ticket, winSet);
        boolean bonusHit = ticket.numbers().contains(bonus);
        return Rank.of(match, bonusHit);
    }

    // 매칭 개수 세기
    private int countMatches(Lotto ticket, Set<Integer> winSet) {
        int match = 0;
        for (int n : ticket.numbers()) {
            if (winSet.contains(n)) {
                match++;
            }
        }
        return match;
    }

    // Rank 집계 맵 초기화
    private Map<Rank, Integer> initRankMap() {
        Map<Rank, Integer> map = new EnumMap<>(Rank.class);
        map.put(Rank.FIRST, 0);
        map.put(Rank.SECOND, 0);
        map.put(Rank.THIRD, 0);
        map.put(Rank.FOURTH, 0);
        map.put(Rank.FIFTH, 0);
        return map;
    }
}
