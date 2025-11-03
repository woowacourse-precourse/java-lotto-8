package lotto.model.service;

import lotto.model.Lotto;
import lotto.model.Lottos;

public class LottoIssuanceService {

    public static Lottos issueLotto(int lottoCount){
        Lottos lottos = new Lottos();
        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(NumberGenerator.generateNumbers());
            lottos.addLotto(lotto);
        }

        return lottos;
    }

}
