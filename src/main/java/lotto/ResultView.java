package lotto;

import java.util.List;
import java.util.Map;

/**
 * ResultView 클래스는 로또 게임의 결과 출력을 담당한다.
 * - 구매한 로또 번호 출력
 * - 당첨 통계 출력
 * - 총 수익률 출력
 */
public class ResultView {

    /**
     * 사용자가 구매한 로또 번호를 출력한다.
     *
     * @param lottos 구매한 로또 목록
     */
    public static void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    /**
     * 당첨 통계 및 수익률을 출력한다.
     *
     * @param result LottoResult 객체 (등수별 결과 정보)
     * @param totalAmount 총 구입 금액
     */
    public static void printStatistics(LottoResult result, int totalAmount) {
        System.out.println("당첨 통계\n---");
        Map<Rank, Integer> results = result.getResults();
        System.out.println("3개 일치 (5,000원) - " + results.get(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + results.get(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + results.get(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + results.get(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + results.get(Rank.FIRST) + "개");
        System.out.println("총 수익률은 " + result.calculateProfitRate(totalAmount) + "%입니다.");
    }
}