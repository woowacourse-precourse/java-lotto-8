package lotto.presentation.view;

import java.util.Collections;
import java.util.List;
import lotto.Lotto;
import lotto.LottoNumber;
import lotto.Lottos;
import lotto.util.LottoNumberConvertor;

public class OutputView {

    private OutputView() {
    }

    public static void renderLottos(Lottos lottos) {
        System.out.printf("%d개를 구매했습니다.\n", lottos.size());
        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> numbers = LottoNumberConvertor.toInts(lotto.getNumbers());
            List<Integer> sortedNumbers = numbers.stream().sorted().toList();
            System.out.println(sortedNumbers);
        }
    }
}
