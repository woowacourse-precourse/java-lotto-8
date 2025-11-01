package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import lotto.LottoUtil;
import lotto.service.LottoService;
import lotto.view.PurchaseAmountInput;
import lotto.view.output.ConsoleOutput;

public class LottoController {

    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }


    public void run() {

        ConsoleOutput.printPurchaseAmount();
        int price = PurchaseAmountInput.readPrice();

        LottoUtil.validateAmount(price);
        int ticketCount = LottoUtil.purchaseLotto(price);


        lottoService.generateTickets(ticketCount, () -> Randoms.pickUniqueNumbersInRange(1,45,6));

        ConsoleOutput.printLottoInputNumber();
        ConsoleOutput.printBonusNumber();
        int bonusNum = Integer.parseInt(Console.readLine());
        lottoService.initWinning();


        lottoService.evaluateWinningResults(bonusNum);
        lottoService.print();
    }
}
