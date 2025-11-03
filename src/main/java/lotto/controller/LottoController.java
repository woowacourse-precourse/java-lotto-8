package lotto.controller;

import java.util.HashMap;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoMatcher;
import lotto.domain.LottoProfitCalculator;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.domain.WinningNumber;
import lotto.view.Input;
import lotto.view.LottoPrinter;

public class LottoController {
    public void run() {
        int purchaseAmount = inputPurchaseAmount();

        List<Lotto> lottos = purchaseLottos(purchaseAmount);

        WinningLotto winningLotto = inputWinningLotto();

        HashMap<LottoRank, Integer> matchResult = matchLottos(lottos, winningLotto);
        printResults(matchResult, purchaseAmount);
    }

    private int inputPurchaseAmount() {
        LottoPrinter.printPurchaseAmountPrompt();
        int purchaseAmount = Input.readPurchaseAmount();
        System.out.println();
        return purchaseAmount;
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        List<Lotto> lottos = LottoMachine.buy(purchaseAmount);
        LottoPrinter.printPurchasedLottos(lottos);
        System.out.println();
        return lottos;
    }

    private WinningLotto inputWinningLotto() {
        LottoPrinter.printWinningNumberPrompt();
        WinningNumber winningNumber = new WinningNumber(Input.readWinningNumbers());

        LottoPrinter.printBonusNumberPrompt();
        BonusNumber bonusNumber = new BonusNumber(Input.readBonusNumber());

        return new WinningLotto(winningNumber, bonusNumber);
    }

    private HashMap<LottoRank, Integer> matchLottos(List<Lotto> lottos, WinningLotto winningLotto) {
        return LottoMatcher.match(lottos, winningLotto);
    }

    private void printResults(HashMap<LottoRank, Integer> matchResult, int purchaseAmount) {
        LottoPrinter.printMatchStatistics(matchResult);

        double profitRate = LottoProfitCalculator.calculateProfitRate(matchResult, purchaseAmount);
        LottoPrinter.printProfitRate(profitRate);
    }
}
