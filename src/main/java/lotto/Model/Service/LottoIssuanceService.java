package lotto.Model.Service;

import lotto.Model.Lotto;
import lotto.Model.Lottos;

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
