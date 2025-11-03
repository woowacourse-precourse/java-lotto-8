package lotto.controller;

import lotto.domain.LottoPurchaseAmount;
import lotto.domain.LottoTicket;
import lotto.util.LottoAgency;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoAgency lottoAgency;

    public LottoController(
            InputView inputView,
            OutputView outputView,
            LottoAgency lottoAgency
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoAgency = lottoAgency;
    }

    public void start() {
        LottoPurchaseAmount lottoPurchaseAmount = readPurchaseAmount();
        outputView.printBuyingLottoQuantity(lottoPurchaseAmount);

        LottoTicket autoTicket = lottoAgency.createAutoTicket(lottoPurchaseAmount);
        outputView.printLottoTicket(autoTicket);
    }

    private LottoPurchaseAmount readPurchaseAmount() {
        try {
            return LottoPurchaseAmount.parse(inputView.inputAmount());
        } catch (IllegalArgumentException e) {
            outputView.printException(e);
            return readPurchaseAmount();
        }
    }
}
