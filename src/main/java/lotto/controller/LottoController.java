package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.domain.LottoResults;
import lotto.domain.PurchaseAmount;
import lotto.domain.PurchasedLottoes;
import lotto.domain.WinningLotto;
import lotto.view.Input;
import lotto.view.Output;

public class LottoController {
    private LottoController() {
    }

    public static void run() {
        PurchaseAmount amount = Input.readValidPurchaseAmount();
        Output.printPurchaseConfirmation(amount.getLottoCount());

        List<Lotto> lottoes = generateLottoes(amount.getLottoCount());
        PurchasedLottoes purchasedLottes = PurchasedLottoes.from(lottoes);

        Output.printPurchasedLottoes(purchasedLottes.getLottoes());

        WinningLotto winningLotto = readValidWinningLotto();

        LottoResults lottoResults = purchasedLottes.checkResults(winningLotto);

        printOutput(
            lottoResults,
            lottoResults.calculateProfitRate(amount.getAmount()));
    }

    private static void printOutput(LottoResults lottoResults, double profitRate) {
        Output.printResultHeader();
        Output.printWinningStatistics(lottoResults);
        Output.printTotalReturnRate(profitRate);
    }

    private static List<Lotto> generateLottoes(int count) {
        List<List<Integer>> numberLists = LottoGenerator.getLottoTickets(count);
        List<Lotto> lottoes = new ArrayList<>();
        for (List<Integer> numbers : numberLists) {
            Lotto lotto = new Lotto(numbers);
            lottoes.add(lotto);
        }
        return lottoes;
    }

    private static WinningLotto readValidWinningLotto() {
        Lotto winningNumbers = Input.readValidWinningNumbers();

        while (true) {
            try {
                BonusNumber bonusNumber = Input.readValidBonusNumber();
                return WinningLotto.from(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                Output.printErrorMessage(e.getMessage());
            }
        }
    }
}