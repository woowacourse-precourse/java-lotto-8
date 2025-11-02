package lotto.controller;

import static lotto.global.Constants.LOTTO_PRICE;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import lotto.global.LottoNumbersGenerator;
import lotto.model.Lotto;
import lotto.model.LottoStatistics;
import lotto.model.PrizeNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<Lotto> lottos = purchaseLottosWithUserInput();
        PrizeNumbers prizeNumbers = decidePrizeNumbersWithUserInput();

        calculateAndPrintLottoStatistics(lottos, prizeNumbers);
    }

    private List<Lotto> purchaseLottosWithUserInput() {
        int lottoPurchaseAmount =
                readInputWithRetry(inputView::readLottoPurchaseAmount, outputView::queryForLottoPurchase);
        int lottoCount = lottoPurchaseAmount / LOTTO_PRICE;

        outputView.printLottoCount(lottoCount);
        List<Lotto> lottos = purchaseLottos(lottoCount);
        outputView.printLottoNumbers(lottos);

        return lottos;
    }

    private PrizeNumbers decidePrizeNumbersWithUserInput() {
        List<Integer> prizes = readInputWithRetry(inputView::readPrizeNumbers, outputView::queryForPrizeNumbers);
        PrizeNumbers prizeNumbers = new PrizeNumbers(prizes);
        int bonusNumber = readInputWithRetry(() -> inputView.readBonusNumber(prizes), outputView::queryForBonusNumber);
        prizeNumbers.addBonusNumber(bonusNumber);

        return prizeNumbers;
    }

    private void calculateAndPrintLottoStatistics(List<Lotto> lottos, PrizeNumbers prizeNumbers) {
        LottoStatistics lottoStatistics = new LottoStatistics(lottos, prizeNumbers);
        lottoStatistics.calculate();
        outputView.printLottoStatistics(lottoStatistics.getStatistics());
        outputView.printTotalProfitRate(lottoStatistics.getTotalProfitRate());
    }

    private List<Lotto> purchaseLottos(int lottoCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            List<Integer> lottoNumbers = LottoNumbersGenerator.generateLottoNumbers();
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }

        return lottos;
    }

    private <T> T readInputWithRetry(Supplier<T> supplier, Runnable runner) {
        while (true) {
            try {
                runner.run();
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
