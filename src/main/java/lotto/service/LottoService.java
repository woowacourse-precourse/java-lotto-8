package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoService {

    /**
     * 구매한 로또들의 당첨 통계를 계산합니다.
     * @param lottos 구매한 로또 목록
     * @param winningLotto 당첨 번호
     * @return 등수(Rank)별 당첨 개수를 담은 Map
     */
    public Map<Rank, Integer> calculateStatistics(List<Lotto> lottos, WinningLotto winningLotto) {
        // EnumMap을 사용하면 Enum 순서대로 정렬되며, 성능상 이점이 있음
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        // 모든 Rank를 0으로 초기화
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = winningLotto.calculateRank(lotto);
            statistics.put(rank, statistics.get(rank) + 1);
        }

        return statistics;
    }

    /**
     * 총 수익률을 계산합니다.
     * @param statistics 당첨 통계
     * @param purchaseAmount 총 구입 금액
     * @return 수익률 (소수점 둘째 자리에서 반올림)
     */
    public double calculateProfitRate(Map<Rank, Integer> statistics, int purchaseAmount) {
        long totalPrize = 0;
        for (Rank rank : statistics.keySet()) {
            totalPrize += (long) rank.getPrize() * statistics.get(rank);
        }

        if (purchaseAmount == 0) {
            return 0.0;
        }

        double profitRate = ((double) totalPrize / purchaseAmount) * 100.0;

        // 소수점 둘째 자리에서 반올림 (예: 123.456 -> 123.5)
        return Math.round(profitRate * 10) / 10.0;
    }

    /**
     * 구입 금액만큼 로또를 발행합니다.
     */
    public List<Lotto> issueLottos(int purchaseAmount) {
        int lottoCount = calculateLottoCount(purchaseAmount);

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    /**
     * 구매한 로또 개수를 반환합니다.
     */
    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / 1000;
    }

    /**
     * 1개의 로또를 생성합니다.
     */
    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }
}