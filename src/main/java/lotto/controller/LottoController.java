package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.service.LottoShop;
import lotto.config.AppConfig;
import lotto.service.LottoService;
import lotto.view.*;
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
