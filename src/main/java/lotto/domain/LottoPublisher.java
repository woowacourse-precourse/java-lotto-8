package lotto.domain;

import lotto.common.LottoConstraint;
import lotto.generator.LottoNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class LottoPublisher {


    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoPublisher(LottoNumberGenerator lottoNumberGenerator){
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public List<Lotto> publishLotto(int budget){
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < budget / LottoConstraint.LOTTO_PRICE_UNIT.getValue(); i++) {
            lottos.add(new Lotto(lottoNumberGenerator.generateLottoNumbers()));
        }
        return lottos;
    }
}
