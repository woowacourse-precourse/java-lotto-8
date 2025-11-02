package lotto.view;

import java.util.List;

public class OutputView {
    public void requestPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printError(IllegalArgumentException e) {
        System.out.println(e.getMessage());
        ;
    }

    public void printLottoCount(int lottoCount) {
        System.out.println("\n" + lottoCount + "개를 구매했습니다.");
    }

    public void printPurchasedLotto(List<Integer> numbers) {
        System.out.println(numbers
        );
    }

    public void requestWinningNumber() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
    }

    public void requestBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
    }
}
