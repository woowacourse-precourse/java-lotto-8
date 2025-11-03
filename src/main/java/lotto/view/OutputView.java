package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Prize;
import java.util.List;
import java.util.Map;

public class OutputView {


    public void printPurchasedLottos(List<Lotto> lottos) {
        System.out.println(String.format("\n%d개를 구매했습니다.", lottos.size()));
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(LottoResult result) {
        System.out.println("\n당첨 통계");
        System.out.println("---");
        List<Prize> printOrder = List.of(
                Prize.FIFTH, Prize.FOURTH, Prize.THIRD, Prize.SECOND, Prize.FIRST
        );
        Map<Prize, Integer> stats = result.getStatistics();

        for (Prize prize : printOrder) {
            String description = prize.getDescription();
            int count = stats.getOrDefault(prize, 0);
            System.out.println(String.format("%s - %d개", description, count));
        }
    }

    public void printROI(double roi) {
        System.out.println(String.format("총 수익률은 %.1f%%입니다.", roi));
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
