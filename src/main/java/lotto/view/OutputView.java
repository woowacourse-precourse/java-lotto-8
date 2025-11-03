package lotto.view;


import lotto.domain.lotto.Lotto;

import java.util.List;

public class OutputView {
    private static final String LOTTO_COUNTS_MESSAGE = "개를 구매했습니다.";

    public static void printLottos (int lottoCount, List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottoCount + LOTTO_COUNTS_MESSAGE);
        lottos.forEach(lotto -> System.out.println(lotto.getNumbers()));
    }
}
