package lotto;

import java.util.List;

public class LottoGame {
    public void run() {
        LottoGameUI lottoGameUI = new LottoGameUI();
        LottoBusinessLogic lottoBusinessLogic = new LottoBusinessLogic();
        int purchaseAmount = lottoGameUI.readPurchaseAmount();
        int numOfLottoes = lottoBusinessLogic.caculatePurchaseNum(purchaseAmount);
        List<Lotto> lottoes = lottoBusinessLogic.issueLottoes(numOfLottoes);
        lottoGameUI.printOutLottoes(numOfLottoes, lottoes);

        List<Integer> winningNumbers = lottoGameUI.readWinningNumbers();
        int bonusNumber = lottoGameUI.readBonusNumber();
        List<LottoResult> lottoResults = lottoBusinessLogic.match(lottoes, lottoBusinessLogic, bonusNumber,
                winningNumbers);
        lottoGameUI.showResult(lottoResults);
        double rate = lottoBusinessLogic.calculateInvestRate(lottoResults, purchaseAmount);
        lottoGameUI.printOutRate(rate);
    }


}
