package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.LottoUtil;
import lotto.config.AppConfig;
import lotto.service.LottoService;
import lotto.view.*;
import lotto.view.output.ConsoleOutput;

import java.util.List;

public class LottoController {

    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;

    }


    public void run() {

        ConsoleOutput.printPurchaseAmount();
        int totalPrice = (Integer)getInputValue(AppConfig.getPurchaseAmountInput());

        int ticketCount = LottoUtil.purchaseLotto(totalPrice);
        ConsoleOutput.printPurchaseCount(ticketCount);

        lottoService.generateTickets(ticketCount, () -> Randoms.pickUniqueNumbersInRange(1,45,6));

        ConsoleOutput.printLottoInputNumber();
        List<Integer> numbers =  (List<Integer>)getInputValue(AppConfig.getWinningNumberInput());
        Lotto lotto = new Lotto(numbers);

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
