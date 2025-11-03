package lotto.domain;

import lotto.generator.LottoNumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class LottoPublisher {

    private static final int  LOTTO_PRICE_UNIT = 1000;

    private final LottoNumberGenerator lottoNumberGenerator;

    public LottoPublisher(LottoNumberGenerator lottoNumberGenerator){
        this.lottoNumberGenerator = lottoNumberGenerator;
    }

    public List<Lotto> publishLotto(int budget){
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < budget / LOTTO_PRICE_UNIT; i++) {
            lottos.add(new Lotto(lottoNumberGenerator.generateLottoNumbers()));
        }
        return lottos;
    }
}
