package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.LottoUtil;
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
        int totalPrice = (Integer) getInputValue(new RetryProxyInput(new PurchaseAmountInput()));

        int ticketCount = LottoUtil.purchaseLotto(totalPrice);


        lottoService.generateTickets(ticketCount, () -> Randoms.pickUniqueNumbersInRange(1,45,6));

        ConsoleOutput.printLottoInputNumber();
        List<Integer> numbers =  (List<Integer>)getInputValue(new RetryProxyInput(new WinningNumbersInput()));
        Lotto lotto = new Lotto(numbers);
        ConsoleOutput.printBonusNumber();
        int bonusNum = (Integer) getInputValue(new RetryProxyInput(new BonusNumberInput()));
        lottoService.initWinning();


        lottoService.evaluateWinningResults(bonusNum);
        lottoService.print();
    }

    private Object getInputValue(Input input) {
        return input.readInput();
    }
}
