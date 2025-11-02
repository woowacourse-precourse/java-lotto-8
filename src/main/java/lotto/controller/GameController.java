package lotto.controller;

import lotto.constant.MessageConstants;
import lotto.domain.*;
import lotto.service.*;

public class GameController {
    private final MoneyService moneyService;
    private final LottoNumberService lottoNumberService;
    private final WinningNumberService winningNumberService;
    private final BonusNumberService bonusNumberService;
    private final ResultService resultService;

    public GameController() {
        this.moneyService = new MoneyService();
        this.lottoNumberService = new LottoNumberService();
        this.winningNumberService = new WinningNumberService();
        this.bonusNumberService = new BonusNumberService();
        this.resultService = new ResultService();
    }

    public void start(){
        Money money = moneyService.fetchValidatedMoney();
        Lottos lottos = lottoNumberService.createLottos(money);
        printLottos(lottos);
        Lotto winningNumbers = winningNumberService.fetchWinningNumber();
        WinningLotto winningLotto = bonusNumberService.fetchValidatedBonus(winningNumbers);
        Result result = resultService.createResult(lottos, winningLotto);
        printResult(result, money);
    }

    private void printLottos(Lottos lottos){
        System.out.println("\n"+lottos.getLottosCount()+ MessageConstants.LOTTO_PURCHASE);
        System.out.println(lottos.getLottosPrintFormat());
    }

    private void printResult(Result result, Money money){
        System.out.println(MessageConstants.RESULT_OVERVIEW);
        System.out.print(result.getMatchResultPrintFormat());
        float profit = result.calculateProfitPercent(money);
        System.out.printf(MessageConstants.PROFIT_MESSAGE,profit);
    }
}
