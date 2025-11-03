package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.EnumMap; // import
import java.util.List;
import java.util.Map; // import
import java.util.stream.Stream;
import lotto.Lotto;
import lotto.domain.LottoConfig;
import lotto.domain.LottoResult; // import
import lotto.domain.Rank; // import
import lotto.domain.WinningLotto; // import

public class LottoService {
    // ... (calculateLottoCount, generateLottos, createOneLotto) ...
    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LottoConfig.LOTTO_PRICE;
    }

    public List<Lotto> generateLottos(int count) {
        return Stream.generate(this::createOneLotto)
                .limit(count)
                .toList();
    }

    private Lotto createOneLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConfig.MIN_LOTTO_NUMBER,
                LottoConfig.MAX_LOTTO_NUMBER,
                LottoConfig.LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }

    /**
     * 구매한 로또들과 당첨 번호를 비교하여 당첨 통계를 생성합니다.
     *
     * @param userLottos   구매한 로또 리스트
     * @param winningLotto 당첨 번호 객체
     * @return 당첨 통계 결과 (LottoResult)
     */
    public LottoResult calculateStatistics(List<Lotto> userLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        // 모든 Rank를 0으로 초기화
        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0);
        }

        // 당첨된 로또의 등수를 카운트
        userLottos.stream()
                .map(winningLotto::calculateRank) // 각 로또의 등수 계산
                .forEach(rank -> rankCounts.put(rank, rankCounts.get(rank) + 1));

        return new LottoResult(rankCounts);
    }

    /**
     * 총 수익률을 계산합니다.
     *
     * @param totalPrize     총 당첨금
     * @param purchaseAmount 총 구입 금액
     * @return 수익률 (e.g., 62.5)
     */
    public double calculateProfitRate(long totalPrize, int purchaseAmount) {
        return ((double) totalPrize / purchaseAmount) * LottoConfig.PERCENT_MULTIPLIER;
    }
}