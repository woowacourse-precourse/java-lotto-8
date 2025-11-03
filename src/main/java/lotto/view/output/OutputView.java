package lotto.view.output;

import lotto.domain.Lottos;

public class OutputView {

    public void printLottoPurchaseAmountPrompt() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printPurchaseLottos(Lottos lottos) {
        System.out.println("개를 구매했습니다."); // TODO: 몇 개 샀는지 추가
        // TODO: 산 로또 전부 출력
    }

    public void printWinningNumbersPrompt() {
        System.out.println("당첨 번호를 입력해주세요.");
    }

    public void printBonusNumberPrompt() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }
}
