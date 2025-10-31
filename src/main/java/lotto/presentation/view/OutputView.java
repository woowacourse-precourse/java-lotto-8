package lotto.presentation.view;

import java.util.List;
import lotto.Lotto;
import lotto.LottoNumber;
import lotto.util.LottoNumberConvertor;

public class OutputView {

    private OutputView() {
    }

    public static void renderLottos(List<Lotto> lottos) {
        System.out.printf("%d개를 구매했습니다.\n", lottos.size());
        for (Lotto lotto : lottos) {
            List<LottoNumber> numbers = lotto.getNumbers();
            System.out.println(LottoNumberConvertor.toInts(numbers));
        }
    }
}
