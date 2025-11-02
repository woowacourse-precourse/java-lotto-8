package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.service.LottoIssuer;
import lotto.service.StatisticsCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.function.Supplier;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoIssuer lottoIssuer;
    private final StatisticsCalculator statisticsCalculator;

    public LottoGameController(InputView inputView, OutputView outputView, LottoIssuer lottoIssuer, StatisticsCalculator statisticsCalculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoIssuer = lottoIssuer;
        this.statisticsCalculator = statisticsCalculator;
    }

    public void run() {
        // 1. 로또 구입
        long purchaseAmount = readPurchaseAmountWithRetry();
        List<Lotto> lottos = lottoIssuer.issueLottos(purchaseAmount);
        outputView.printIssuedLottos(lottos);

        // 2. 당첨 번호 및 보너스 번호 입력
        WinningLotto winningLotto = readWinningLottoWithRetry();

        // 3. 당첨 통계 계산
        LottoResult lottoResult = statisticsCalculator.calculate(lottos, winningLotto);
        outputView.printStatistics(lottoResult);

        // 4. 수익률 계산 및 출력
        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        outputView.printProfitRate(profitRate);
    }

    /**
     * 입력 예외 발생 시 에러 메시지를 출력하고 다시 입력을 받는 범용 래퍼
     */
    private <T> T retryOnException(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private long readPurchaseAmountWithRetry() {
        return retryOnException(inputView::readPurchaseAmount);
    }

    private WinningLotto readWinningLottoWithRetry() {
        // 1. 당첨 번호 입력 (성공할 때까지 반복)
        Lotto winningNumbers = retryOnException(inputView::readWinningNumbers);

        // 2. 보너스 번호 입력 (성공할 때까지 반복)
        // 보너스 번호는 당첨 번호와 중복 검사도 해야 하므로 별도 루프
        while (true) {
            try {
                int bonusNumber = retryOnException(inputView::readBonusNumber);
                // 당첨 번호와 보너스 번호를 합쳐 검증
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
