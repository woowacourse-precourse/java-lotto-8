package lotto;

import java.util.List;

public class LottoController {

    private final LottoGenerator lottoGenerator;

    LottoController() {
        this.lottoGenerator = new LottoGenerator();
    }

    void run() {
        PurchaseAmount purchaseAmount = initPurchaseAmount();
        Lottos issedLottos = issueLottos(purchaseAmount);
        WinningLotto winningLotto = initWinningLotto();

        LottoStatistics statistics = issedLottos.calculateStatistics(winningLotto);
        printResults(statistics, purchaseAmount);
    }

    private PurchaseAmount initPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.readPurchaseAmount();
                return new PurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lottos issueLottos(PurchaseAmount purchaseAmount) {
        int count = purchaseAmount.getLottoCount();
        OutputView.printPurchaseCount(count);

        List<Lotto> generatedLottos = lottoGenerator.generateLottos(count);
        OutputView.printLottos(generatedLottos);

        return new Lottos(generatedLottos);
    }

    private WinningLotto initWinningLotto() {
        Lotto winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto readWinningNumbers() {
        while (true) {
            try {
                String input = InputView.readWinningNumbers();
                List<Integer> numbers = LottoNumber.parse(input);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int readBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                String input = InputView.readBonusNumber();
                return WinningLotto.validateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private void printResults(LottoStatistics statistics, PurchaseAmount purchaseAmount) {
        OutputView.printStatisticsHeader();
        OutputView.printStatistics(statistics.getResults());

        double profitRate = statistics.calculateProfitRate(purchaseAmount.getAmount());
        OutputView.printProfitRate(profitRate);
    }
}
