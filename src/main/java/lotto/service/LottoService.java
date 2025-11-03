package lotto.service;

import lotto.LottoGame;

public class LottoService {
    public LottoGame setGame(String amountInput) {
        LottoGame lottoGame = new LottoGame(amountInput);
        lottoGame.createLottosForAmount();
        lottoGame.printLottos();

        return lottoGame;
    }

    public double runGame(
            LottoGame lottoGame,
            String winningNumbersInput,
            int bonusNumber) {
        lottoGame.setWinningLotto(winningNumbersInput);
        lottoGame.setBonusNumber(bonusNumber);
        lottoGame.countMatchedLotto();
        lottoGame.printStatistics();
        return lottoGame.calRateOfReturn();
    }
}
