package lotto.views;

import lotto.Lotto;
import lotto.domain.Counter;
import lotto.domain.LottoResult;
import lotto.utils.ProfitCalculator;

import java.util.List;

public class OutputView {
    public void printLottoCount(int lottoCount) {
        System.out.println(lottoCount + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for(Lotto lotto: lottos) {
            System.out.println(lotto);
        }
    }

    public void printStatisticHeader() {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
    }

    public void printResult(Counter counter) {
        LottoResult[] results = LottoResult.values();
        for (int i = results.length - 1; i >= 0; i--) {
            LottoResult result = results[i];
            if (result.getMatches() == -1) continue;

            int matches = result.getMatches();
            String bonusText = "";
            if(result.getHasBonus()) {
                bonusText = ", 보너스 볼 일치";
            }
            int prize = result.getPrize();
            int count = counter.getCount(result);

            System.out.printf("%d개 일치%s (%,d원) - %d개%n",
                    matches, bonusText, prize, count);
        }
    }

    public void printYield(int totalPrize, int inputMoney) {
        double yield = ProfitCalculator.calculateYield(totalPrize, inputMoney);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }

}
