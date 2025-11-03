package lotto.view;

import lotto.domain.Lotto;

import java.util.List;

public class OutputView {

    public static void printPurchaseAmount(int purchaseAmount) {
        System.out.println((purchaseAmount / 1000) + "개를 구매했습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printWinningNumbers(List<Integer> winningNumbers) {
        System.out.println("당첨 번호: " + winningNumbers);
    }

    public static void printBonusNumber(int bonusNumber) {
        System.out.println("보너스 번호: " + bonusNumber);
    }
}