package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Statistics;
import lotto.domain.WinningLotto;
import lotto.util.LottoGenerator;
import lotto.util.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    /**
     * 로또 게임 전체의 흐름을 제어
     */
    public void run() {
        // 1. 로또 구입
        int purchaseAmount = getPurchaseAmountWithRetry();
        Lottos myLottos = purchaseLottos(purchaseAmount);

        // 2. 당첨 번호 입력
        WinningLotto winningLotto = getWinningLottoWithRetry();

        // 3. 당첨 통계 계산 및 출력
        calculateAndPrintResults(myLottos, winningLotto, purchaseAmount);
    }

    /**
     * '구입 금액' 입력 재시도
     */
    private int getPurchaseAmountWithRetry() {
        while (true) {
            try {
                String input = inputView.getPurchaseAmount();
                return Validator.validatePurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private Lottos purchaseLottos(int purchaseAmount) {
        Lottos lottos = LottoGenerator.generateLottos(purchaseAmount); // 로또 생성
        outputView.printPurchasedLottos(lottos); // 출력
        return lottos;
    }

    /**
     * '당첨/보너스 번호' 입력 재시도
     */
    private WinningLotto getWinningLottoWithRetry() {
        // 1. 당첨 번호 (재시도)
        List<Integer> winningNumbers = getWinningNumbersWithRetry();

        // 2. 보너스 번호 (재시도)
        int bonusNumber = getBonusNumberWithRetry(winningNumbers);

        return new WinningLotto(new Lotto(winningNumbers), bonusNumber);
    }

    // 당첨 번호 재시도
    private List<Integer> getWinningNumbersWithRetry() {
        while (true) {
            try {
                String input = inputView.getWinningNumbers();
                return Validator.validateWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    // 보너스 번호 재시도
    private int getBonusNumberWithRetry(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = inputView.getBonusNumber();
                return Validator.validateBonusNumber(input, winningNumbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    /**
     * 최종 결과 계산 및 출력
     */
    private void calculateAndPrintResults(Lottos myLottos, WinningLotto winningLotto, int purchaseAmount) {
        Statistics statistics = myLottos.calculateStatistics(winningLotto);

        outputView.printStatistics(statistics);

        double profitRate = statistics.calculateProfitRate(purchaseAmount);

        outputView.printProfitRate(profitRate);
    }
}