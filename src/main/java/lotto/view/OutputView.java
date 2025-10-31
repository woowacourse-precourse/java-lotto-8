package lotto.view;

import lotto.domain.lotto.Lotto;

import java.util.List;

public class OutputView {

    private final String BUY_COUNT_MESSAGE = "개를 구매했습니다.";

    public void printLottosNumber(List<Lotto> buyLottos) {
        System.out.println("\n" + buyLottos.size() + BUY_COUNT_MESSAGE);

        buyLottos.forEach(lotto -> {
            System.out.println(lotto.getNumbers().toString());
        });

        System.out.println();
    }

}
