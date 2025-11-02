package lotto.controller;
import lotto.model.*;
import lotto.view.*;

import java.util.List;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final AmountCalculator amountCalculator = new AmountCalculator();
    private final LottoNumberParser lottoNumberParser = new LottoNumberParser();

    public void run() {
        int purchaseAmount = inputView.inputAmount();
        int count = amountCalculator.calculateLottoCount(purchaseAmount);

        // 구매한 복권 수 출력
        outputView.printLottoCount(count);

        // 복권 번호 출력
        Lottos lottos = new Lottos(count);
        outputView.printLottos(lottos.getLottos());

        // 당첨 번호 입력
        String inputLotto = inputView.inputNumbers();
        List<Integer> input = lottoNumberParser.parser(inputLotto);
        Lotto mylotto = new Lotto(input);

        // 보너스 번호 입력
        int bonusNumber = inputView.inputBonusNumber();

        // 당첨 통계 출력
        LottoResult lottoResult = new LottoResult();
        List<LottoMatchResult> results = lottoResult.getResult(lottos, mylotto, bonusNumber);

        LottoStatistics statistics = new LottoStatistics(results);
        outputView.printResult(statistics);

        // 수익률 출력
        double profitRate = ProfitRateCalculator.calculateProfitRate(statistics, purchaseAmount);
        outputView.printProfitRate(profitRate);
    }
}
