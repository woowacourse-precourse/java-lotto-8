package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static lotto.domain.constant.LottoConfig.LOTTO_PRICE;

/**
 * 여러 장의 로또를 관리하는 일급 컬렉션
 */
public class Lottos {

    private final List<Lotto> lottos;

    private Lottos(List<Lotto> lottos) {
        this.lottos = new ArrayList<>(lottos);
    }

    /**
     * 로또 목록으로 Lottos를 생성한다.
     *
     * @param lottos 로또 목록
     * @return 새 Lottos 인스턴스
     */
    public static Lottos from(List<Lotto> lottos) {
        return new Lottos(lottos);
    }

    /**
     * 구입 금액으로 구매 가능한 로또 개수를 계산한다.
     *
     * @param purchaseAmount 구입 금액
     * @return 구매 가능한 로또 개수
     */
    public static int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    /**
     * 로또 개수를 반환한다.
     *
     * @return 로또 개수
     */
    public int size() {
        return lottos.size();
    }

    /**
     * 불변 로또 목록을 반환한다.
     *
     * @return 불변 로또 목록
     */
    public List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }

    /**
     * 구매한 로또들의 당첨 통계를 계산한다.
     *
     * @param winningNumbers 당첨 번호
     * @return 당첨 통계
     */
    public LottoWinningStatistics calculateWinningStatistics(LottoWinningNumbers winningNumbers) {
        Map<Rank, Integer> statistics = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }

        for (Lotto lotto : lottos) {
            Rank rank = LottoResult.calculateRank(lotto, winningNumbers);
            statistics.merge(rank, 1, Integer::sum);
        }

        return new LottoWinningStatistics(statistics);
    }
}
