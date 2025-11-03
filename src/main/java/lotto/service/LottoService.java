package lotto.service;

import lotto.domain.Lotto;
import lotto.util.LottoNumberGenerator;
import java.util.List;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;

    // 구입 금액만큼 로또를 구매
    public List<Lotto> buyLottos(int purchaseAmount) {
        int lottoCount = purchaseAmount / LOTTO_PRICE;
        return LottoNumberGenerator.generateLottos(lottoCount);
    }
}