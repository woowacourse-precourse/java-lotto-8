package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoService;
import lotto.validation.PurchaseAmountValidator;
import lotto.validation.WinningNumberValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        LottoService lottoService = new LottoService();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        PurchaseAmountValidator purchaseAmountValidator = new PurchaseAmountValidator();
        WinningNumberValidator winningNumberValidator = new WinningNumberValidator();

        LottoController lottoController = new LottoController(lottoService, inputView, outputView,
                purchaseAmountValidator, winningNumberValidator);

        lottoController.run();
    }
}
