package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.Lottos;

public class LottoServiceImpl implements LottoService {

    private Lottos lottos;

    @Override
    public Lottos generateLottos(int amount) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottoList.add(Lotto.auto());
        }
        lottos = new Lottos(lottoList);
        return lottos;
    }
}
