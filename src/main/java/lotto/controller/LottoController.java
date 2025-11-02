package lotto.controller;

import lotto.model.*;
import lotto.view.*;

import java.util.List;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        int purchaseAmount = inputView.inputAmount();
        int count = calculateLottoCount(purchaseAmount);

        Lottos lottos = createLottos(count);
        Lotto mylotto = inputMyLotto();
        int bonusNumber = inputView.inputBonusNumber();
        List<LottoMatchResult> results = getLottoResults(lottos, mylotto, bonusNumber);

        LottoStatistics statistics = new LottoStatistics(results);
        outputView.printResult(statistics);

        printProfitRate(statistics, purchaseAmount);
    }

    private int calculateLottoCount(int purchaseAmount) {
        AmountCalculator amountCalculator = new AmountCalculator();
        int count = amountCalculator.calculateLottoCount(purchaseAmount);
        outputView.printLottoCount(count);
        return count;
    }

    private Lottos createLottos(int count) {
        Lottos lottos = new Lottos(count);
        outputView.printLottos(lottos.getLottos());
        return lottos;
    }

    private Lotto inputMyLotto() {
        String inputLotto = inputView.inputNumbers();
        List<Integer> numbers;
        LottoNumberParser lottoNumberParser = new LottoNumberParser();

        while (true) {
            try {
                numbers = lottoNumberParser.parser(inputLotto);
                Lotto myLotto= new Lotto(numbers);
                Validator.lottoNumberValidate(myLotto);
                return myLotto;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                inputLotto = inputView.inputNumbers();
            }
        }
    }

    private List<LottoMatchResult> getLottoResults(Lottos lottos, Lotto winningLotto, int bonusNumber) {
        LottoResult lottoResult = new LottoResult();
        return lottoResult.getResult(lottos, winningLotto, bonusNumber);
    }

    private void printProfitRate(LottoStatistics statistics, int purchaseAmount) {
        double profitRate = ProfitRateCalculator.calculateProfitRate(statistics, purchaseAmount);
        outputView.printProfitRate(profitRate);
    }
}
