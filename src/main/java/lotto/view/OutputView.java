package lotto.view;

import lotto.model.Lotto;

import java.util.List;

public class OutputView {
    private OutputView() {
    }

    public static void printPurchaseResult(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.forEach(lotto -> System.out.println(lotto));
    }
}
