package lotto.service;

import lotto.LottoGame;

public class LottoService {
    public LottoGame setGame(String amountInput) {
        LottoGame lottoGame = new LottoGame(amountInput);
        lottoGame.createLottosForAmount();
        lottoGame.printLottos();

        return lottoGame;
    }

}
