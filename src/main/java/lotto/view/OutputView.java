package lotto.view;

import lotto.Lotto;

import java.util.List;

public class OutputView {

    public static void showLottoResult(int count, List<Lotto> tickets) {
        System.out.println(count + "개를 구매했습니다.");
        for (Lotto lotto : tickets) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println("\n");
    }
}
