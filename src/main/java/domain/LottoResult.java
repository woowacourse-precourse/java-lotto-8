package domain;

import java.util.EnumMap;
import java.util.function.BiConsumer;

/**
 * 로또 구매 결과를 관리하는 일급 컬렉션
 */
public final class LottoResult {

    // 로또 당첨 결과를 저장하는 EnumMap
    private final EnumMap<LottoRank, Integer> lottoResults;

    public LottoResult() {
        this.lottoResults = new EnumMap<>(LottoRank.class);

        for (LottoRank rank : LottoRank.values()) {
            this.lottoResults.put(rank, 0);
        }
    }

    public void add(LottoRank rank) {
        lottoResults.put(rank, lottoResults.get(rank) + 1);
    }

    public void forEach(BiConsumer<LottoRank, Integer> action) {
        lottoResults.forEach(action);
    }

    /**
     * 총 당첨금을 반환하는 메서드
     *
     * @return
     */
    private long calculateTotalWinnings() {
        return lottoResults.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getWinnings() * e.getValue())
                .sum();
    }

    /**
     * 수익률(%)을 계산하여 반환하는 메서드
     *
     * @param amount
     * @return
     */
    public double yield(int amount) {
        return (double) calculateTotalWinnings() / amount * 100;
    }
}
