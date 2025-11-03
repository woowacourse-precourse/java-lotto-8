package lotto.view;

import java.util.List;

public class OutputView {

    public static void printPurchaseAmount(int amount) {
        System.out.println(amount / 1000 + "개를 구매했습니다.");
    }

    public static void printWinningNumbers(List<Integer> numbers) {
        System.out.println("당첨 번호: " + numbers);
    }

    public static void printBonusNumber(int bonus) {
        System.out.println("보너스 번호: " + bonus);
    }
}