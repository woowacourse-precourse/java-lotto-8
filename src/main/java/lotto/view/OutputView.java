package lotto.view;

import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.dto.LottoResultDTO;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottoList(int amount, List<Lotto> lottoList) {

        System.out.println();
        System.out.println(amount + "개를 구매했습니다.");

        for (Lotto lotto : lottoList) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printResult(LottoResultDTO result) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Long> rankCounts = result.rankCounts();

        System.out.printf("3개 일치 (5,000원) - %d개\n", rankCounts.getOrDefault(Rank.FIFTH, 0L));
        System.out.printf("4개 일치 (50,000원) - %d개\n", rankCounts.getOrDefault(Rank.FOURTH, 0L));
        System.out.printf("5개 일치 (1,500,000원) - %d개\n", rankCounts.getOrDefault(Rank.THIRD, 0L));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n", rankCounts.getOrDefault(Rank.SECOND, 0L));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개\n", rankCounts.getOrDefault(Rank.FIRST, 0L));

        System.out.printf("총 수익률은 %.1f%%입니다.", result.profitRate());
    }
}
