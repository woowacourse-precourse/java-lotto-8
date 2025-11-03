package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {
    // 상수 없음

    // 멤버 변수
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);

    // 생성자
    public LottoResult() {
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    // 메서드
    public void add(Rank rank) {
        counts.put(rank, counts.get(rank) + 1);
    }

    public int countOf(Rank rank) {
        return counts.get(rank);
    }

    public long totalPrize() {
        long sum = 0L;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            sum += e.getKey().prize() * e.getValue();
        }
        return sum;
    }

    public void collect(List<Lotto> tickets, WinningNumbers winning) {
        for (Lotto ticket : tickets) {
            add(winning.rankOf(ticket));
        }
    }
}
