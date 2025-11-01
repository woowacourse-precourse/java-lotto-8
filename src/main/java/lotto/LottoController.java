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
        outputView.printPurchaseAmountRequest();
        PurchaseAmount purchaseAmount = PurchaseAmount.from(inputView.readInput());
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchaseAmount.getAmount() / 1000; i++) {
            lottos.add(Lotto.generate());
        }
        List<List<Integer>> purchasedLottos = lottos.stream()
                .map(lotto -> lotto.getNumbers().stream().map(LottoNumber::getNumber).collect(Collectors.toList()))
                .collect(Collectors.toList());
        outputView.printPurchasedLottos(purchasedLottos);
        outputView.printWinningNumbersRequest();
        WinningNumber winningNumber = WinningNumber.from(inputView.readInput());
        outputView.printBonusNumberRequest();
        BonusNumber bonusNumber = BonusNumber.from(inputView.readInput(), winningNumber);
        Result result = Result.of(lottos, winningNumber, bonusNumber);
        outputView.printResult(result.getResult());
        outputView.printProfitRate(result.getPrize(), purchaseAmount.getAmount());
    }
}
