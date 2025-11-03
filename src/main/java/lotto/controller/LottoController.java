package lotto.controller;

import lotto.dto.LottoResult;
import lotto.dto.WinningInfo;
import lotto.input.BonusNumberStrategy;
import lotto.input.BudgetStrategy;
import lotto.input.Input;
import lotto.input.WinningNumbersStrategy;
import lotto.domain.LottoResultCalculator;
import lotto.output.Output;
import lotto.common.Prompt;
import lotto.common.LottoRank;
import lotto.domain.Lotto;
import lotto.domain.LottoPublisher;

import java.util.*;

public class LottoController {

    private final LottoPublisher lottoPublisher;

    public LottoController(LottoPublisher lottoPublisher) {
        this.lottoPublisher = lottoPublisher;
    }

    public void run(){
        int budget = requestBudget();
        List<Lotto> purchasedLottos = purchaseLotto(budget);
        WinningInfo winningInfo = requestWinningInfo();
        LottoResult result = calculateResult(winningInfo, purchasedLottos, budget);
        printResult(result);
    }

    private int requestBudget(){
        return Input.readValue(Prompt.INPUT_BUDGET.getMessage(), new BudgetStrategy());
    }

    private List<Lotto> purchaseLotto(int budget){
        List<Lotto> purchasedLottos = lottoPublisher.publishLotto(budget);
        Output.printPurchasedLottoCount(purchasedLottos.size());
        Output.printPurchasedLottoNumbersASC(purchasedLottos);
        return purchasedLottos;
    }

    private WinningInfo requestWinningInfo(){
        List<Integer> winningNumbers = Input.readValue(Prompt.INPUT_WINNING_NUMBERS.getMessage(), new WinningNumbersStrategy());
        int bonusNumber = Input.readValue(Prompt.INPUT_BONUS_NUMBERS.getMessage(), new BonusNumberStrategy(winningNumbers));
        return new WinningInfo(winningNumbers, bonusNumber);
    }

    private LottoResult calculateResult(WinningInfo winningInfo, List<Lotto> purchasedLottos, int budget){
        LottoResultCalculator lottoResultCalculator = new LottoResultCalculator(
                winningInfo.getWinningNumbers(), winningInfo.getBonusNumber()
        );
        Map<LottoRank, Integer> statistics = lottoResultCalculator.calculateStatistics(purchasedLottos);
        double profitRate = lottoResultCalculator.calculateProfitRate(statistics, budget);

        return new LottoResult(statistics, profitRate);
    }

    private void printResult(LottoResult result){
        Output.printLottoStatistics(result.getStatistics());
        Output.printLottoProfitRate(Math.round(result.getProfitRate()*100)/100.0);
    }
}
