package lotto.view;

import lotto.domain.LottoResult;
import lotto.domain.Lottos;

public class OutputView {
    public void printInputMoneyMessage() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printBuyLottoMessage(Lottos lottos) {
        System.out.println(lottos.count() + "개를 구매했습니다.");
        System.out.println(lottos);
    }

    public void printInputWinningNumberMessage() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void printInputBonusNumberMessage() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printResult(LottoResult lottoResult, double profitRate) {
        System.out.println("당첨 통계\n---");
        System.out.println(lottoResult);
        System.out.printf("총 수익률은 %.1f%%입니다.\n", profitRate);
    }
}
