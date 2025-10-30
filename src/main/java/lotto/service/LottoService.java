package lotto.service;

import lotto.Lotto;
import lotto.lottogenerator.LottoNumbersGenerator;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    private final LottoNumbersGenerator lottoNumbersGenerator;

    public LottoService(LottoNumbersGenerator lottoNumbersGenerator) {
        this.lottoNumbersGenerator = lottoNumbersGenerator;
    }

    public List<Lotto> initializeLottos(int purchaseCount){
        final List<Lotto> lottos = new ArrayList<>();
        for(int i=0;i<purchaseCount;i++){
            List<Integer> lottoNumbers = lottoNumbersGenerator.generateLottoNumbers();
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }
        return lottos;
    }

}
