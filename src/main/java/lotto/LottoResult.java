package lotto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 로또 당첨 결과를 관리하는 클래스
 */
public class LottoResult {
    private final Map<LottoRank, Integer> result;

    public LottoResult() {
        this.result = new HashMap<>();
        initializeResult();
    }

    private void initializeResult() {
        for (LottoRank rank : LottoRank.values()) {
            if (rank != LottoRank.NONE) {
                result.put(rank, 0);
            }
        }
    }

    /**
     * 당첨 등수를 추가한다.
     *
     * @param rank 당첨 등수
     */
    public void addRank(LottoRank rank) {
        if (rank != LottoRank.NONE) {
            result.put(rank, result.get(rank) + 1);
        }
    }

    /**
     * 특정 등수의 당첨 개수를 반환한다.
     *
     * @param rank 조회할 등수
     * @return 당첨 개수
     */
    public int getCount(LottoRank rank) {
        return result.getOrDefault(rank, 0);
    }

    /**
     * 총 당첨 금액을 계산한다.
     *
     * @return 총 당첨 금액
     */
    public long calculateTotalPrizeMoney() {
        long total = 0;
        for (LottoRank rank : result.keySet()) {
            total += (long) rank.getPrizeMoney() * result.get(rank);
        }
        return total;
    }

    /**
     * 수익률을 계산한다.
     *
     * @param purchaseAmount 구입 금액
     * @return 수익률 (소수점 둘째 자리에서 반올림)
     */
    public double calculateProfitRate(int purchaseAmount) {
        long totalPrizeMoney = calculateTotalPrizeMoney();
        double rate = (double) totalPrizeMoney / purchaseAmount * 100;
        return Math.round(rate * 10) / 10.0;
    }

    /**
     * 구매한 로또들과 당첨 번호를 비교하여 결과를 집계한다.
     *
     * @param lottos 구매한 로또 리스트
     * @param winningNumbers 당첨 번호
     */
    public void matchLottos(List<Lotto> lottos, WinningNumbers winningNumbers) {
        for (Lotto lotto : lottos) {
            LottoRank rank = winningNumbers.match(lotto);
            addRank(rank);
        }
    }
}
