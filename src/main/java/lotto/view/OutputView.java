package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoMachine;
import lotto.model.Lottos;

import java.util.List;

public class OutputView {
    public void outputIssueLottos(LottoMachine lottoMachine) {
        Lottos getLottos = lottoMachine.getLottos();
        List<Lotto> lottos = getLottos.getLottos();

        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다");
        for (int i = 0; i < lottos.size(); i++) {
            System.out.println(lottos.get(i));
        }
        System.out.println();
    }
}
