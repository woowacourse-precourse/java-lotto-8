package lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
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
        List<List<Integer>> purchasedLottos = lottos.stream().map(Lotto::getNumbers).collect(Collectors.toList());
        outputView.printPurchasedLottos(purchasedLottos);
        outputView.printWinningNumbersRequest();
        WinningNumber winningNumber = WinningNumber.from(inputView.readInput());

    }
}
