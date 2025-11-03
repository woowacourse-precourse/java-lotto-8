package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoResult;

/**
 * 로또 애플리케이션의 모든 출력을 담당합니다.
 * <p>
 * 이 클래스는 인자로 받는 lotto 객체를 정해진 형식에 맞춰 출력합니다.
 */
public class Output {

    /**
     * 구매한 로또의 총 개수와 각 로또의 번호를 출력합니다.
     *
     * @param lottos 출력할 {@link Lotto} 객체 리스트.
     */
    public void printGeneratedLotto(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");

        for(Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    /**
     * 당첨 통계와 총 수익률을 형식에 맞춰 출력합니다.
     * <p>
     * 5등부터 1등까지의 당첨 개수와 상금, 그리고 최종 수익률을 소수점 첫째 자리 백분율로 출력합니다.
     *
     * @param result 당첨 통계와 수익률 정보가 포함된 {@link LottoResult} 객체.
     */
    public void printLottoResult(LottoResult result) {
        System.out.println("당첨 통계\n---");

        Map<LottoRank, Integer> rankCounts = result.getRankCounts();

        System.out.printf("3개 일치 (%,d원) - %d개\n",
                LottoRank.FIFTH.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FIFTH, 0));

        System.out.printf("4개 일치 (%,d원) - %d개\n",
                LottoRank.FOURTH.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FOURTH, 0));

        System.out.printf("5개 일치 (%,d원) - %d개\n",
                LottoRank.THIRD.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.THIRD, 0));

        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개\n",
                LottoRank.SECOND.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.SECOND, 0));

        System.out.printf("6개 일치 (%,d원) - %d개\n",
                LottoRank.FIRST.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FIRST, 0));

        System.out.printf("총 수익률은 %.1f%%입니다.\n", result.getProfitRate() * 100);
    }
}
