package lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.PurchaseAmount;
import lotto.domain.Result;
import lotto.domain.WinningNumber;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        PurchaseAmount purchaseAmount = readPurchaseAmount();
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchaseAmount.getAmount() / 1000; i++) {
            lottos.add(Lotto.generate());
        }
        List<List<Integer>> purchasedLottos = lottos.stream()
                .map(lotto -> lotto.getNumbers().stream()
                        .map(LottoNumber::getNumber)
                        .collect(Collectors.toList()))
                .collect(Collectors.toList());
        outputView.printPurchasedLottos(purchasedLottos);
        WinningNumber winningNumber = readWinningNumber();
        BonusNumber bonusNumber = readBonusNumber(winningNumber);
        Result result = Result.of(lottos, winningNumber, bonusNumber);
        outputView.printResult(result.getResult());
        outputView.printProfitRate(result.getPrize(), purchaseAmount.getAmount());
    }

    private BonusNumber readBonusNumber(WinningNumber winningNumber) {
        try {
            outputView.printBonusNumberRequest();
            return BonusNumber.from(inputView.readInput(), winningNumber);
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return readBonusNumber(winningNumber);
        }
    }

    private WinningNumber readWinningNumber() {
        try {
            outputView.printWinningNumbersRequest();
            return WinningNumber.from(inputView.readInput());
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return readWinningNumber();
        }
    }

    private PurchaseAmount readPurchaseAmount() {
        try {
            outputView.printPurchaseAmountRequest();
            return PurchaseAmount.from(inputView.readInput());
        } catch (IllegalArgumentException e) {
            outputView.printExceptionMessage(e);
            return readPurchaseAmount();
        }
    }
}
