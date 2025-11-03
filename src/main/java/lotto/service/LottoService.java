package lotto.service;

import lotto.domain.Lotto;
import lotto.util.LottoConstant;

import java.util.List;

public class LottoService {

    public int calculateLottoCount(int purchaseAmount) {
        return purchaseAmount / LottoConstant.LOTTO_PRICE;
    }

    public List<Lotto> generateLottos(int lottoCount) {
        return Lotto.generateLottos(lottoCount);
    }

    public Lotto createWinningLotto(List<Integer> winningNumbers) {
        return new Lotto(winningNumbers);
    }
}
