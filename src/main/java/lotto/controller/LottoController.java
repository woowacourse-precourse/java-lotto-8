package lotto.controller;

import lotto.Input.BonusNumberStrategy;
import lotto.Input.BudgetStrategy;
import lotto.Input.Input;
import lotto.Input.WinningNumbersStrategy;
import lotto.domain.LottoResultCalculator;
import lotto.generator.LottoNumberGenerator;
import lotto.output.Output;
import lotto.common.Prompt;
import lotto.common.LottoRank;
import lotto.domain.Lotto;
import lotto.domain.LottoPublisher;
import lotto.generator.RandomLottoNumberGenerator;

import java.util.*;

public class LottoController {

    private final LottoPublisher lottoPublisher;

    public LottoController(LottoPublisher lottoPublisher) {
        this.lottoPublisher = lottoPublisher;
    }

    public void run(){
        Integer budget = Input.readValue(Prompt.INPUT_BUDGET.getMessage(), new BudgetStrategy());

        List<Lotto> purchasedLottos = lottoPublisher.publishLotto(budget);
        Output.printPurchasedLottoCount(purchasedLottos.size());
        Output.printPurchasedLottoNumbersASC(purchasedLottos);

        List<Integer> winningNumbers = Input.readValue(Prompt.INPUT_WINNING_NUMBERS.getMessage(), new WinningNumbersStrategy());
        int bonusNumber = Input.readValue(Prompt.INPUT_BONUS_NUMBERS.getMessage(), new BonusNumberStrategy(winningNumbers));

        LottoResultCalculator lottoResultCalculator = new LottoResultCalculator(winningNumbers, bonusNumber);
        Map<LottoRank, Integer> statistics = lottoResultCalculator.calculateStatistics(purchasedLottos);
        double profitRate = lottoResultCalculator.calculateProfitRate(statistics, budget);

        Output.printLottoStatistics(statistics);
        Output.printLottoProfitRate(Math.round(profitRate*100)/100.0);
    }
}
