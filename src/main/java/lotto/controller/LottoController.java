package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoShop;
import lotto.config.AppConfig;
import lotto.domain.LottoService;
import lotto.view.input.Input;
import lotto.view.output.ConsoleOutput;

import java.util.List;

public class LottoController {

    private final LottoService lottoService;
    private final LottoShop lottoShop;

    public LottoController(LottoService lottoService, LottoShop lottoShop) {
        this.lottoService = lottoService;
        this.lottoShop = lottoShop;

    }

    public void run() {

        ConsoleOutput.printPurchaseAmount();
        int totalPrice = (Integer)getInputValue(AppConfig.getPurchaseAmountInput());

        int count = LottoShop.purchaseLotto(totalPrice);
        ConsoleOutput.printPurchaseCount(count);
        lottoShop.useTickets(count);

        ConsoleOutput.printLottoInputNumber();
        Lotto lotto = lottoShop.generateLotto((List<Integer>) getInputValue(AppConfig.getWinningNumberInput()));

        ConsoleOutput.printBonusNumber();
        int bonusNum = (Integer) getInputValue(AppConfig.getBonusNumberInput());


        lottoService.initWinning();
        lottoService.evaluateWinningResults(bonusNum, lotto);
        lottoService.print(totalPrice);
    }

    private Object getInputValue(Input input) {
        return input.readInput();
    }
}
