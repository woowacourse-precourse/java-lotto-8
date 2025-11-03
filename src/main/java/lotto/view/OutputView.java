package lotto.view;

import java.math.BigDecimal;
import lotto.model.Lotto;
import lotto.model.Lottos;
import lotto.model.Rank;
import lotto.model.WinningStatistics;

public class OutputView {

    public void outputStart() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void outputLottoAmount(int amount) {
        System.out.println();
        System.out.println(amount + "개를 구매했습니다.");
    }

    public void outputLottos(Lottos lottos) {
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void outputWinningNumbersPrompt() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void outputBonusNumberPrompt() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void outputStatistics(WinningStatistics statistics) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        for (Rank rank : Rank.winningRanks()) {
            System.out.printf(rank.getMessageFormat() + "%n", statistics.getCount(rank));
        }
    }

    public void outputProfitRate(BigDecimal profitRate) {
        System.out.printf("총 수익률은 %s%%입니다.%n", profitRate.toPlainString());
    }

    public void outputError(String message) {
        System.out.println(message);
    }
}
