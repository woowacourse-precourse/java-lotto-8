package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.Rank;

import java.util.List;
import java.util.Map;

/**
 * [기능 목록 4-1, 4-2, 4-3]
 * 콘솔 출력 담당 클래스
 */
public class ResultView {

    // [기능 4-1] 구매한 로또 목록 출력
    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    // [기능 4-2] 당첨 통계 출력
    public void printResult(LottoResult result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> resultMap = result.getResultMap();

        System.out.printf("3개 일치 (5,000원) - %d개%n", resultMap.get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", resultMap.get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", resultMap.get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", resultMap.get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", resultMap.get(Rank.FIRST));

        printProfitRate(result);
    }

    // [기능 4-3] 총 수익률 출력
    private void printProfitRate(LottoResult result) {
        double rate = result.getProfitRate();
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }
}
