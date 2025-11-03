package lotto;

import java.util.List;

/**
 * 로또 게임의 전체 흐름을 제어하는 클래스
 */
public class LottoGame {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoGame() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    /**
     * 로또 게임을 실행한다.
     */
    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        List<Lotto> lottos = lottoMachine.purchaseLottos(purchaseAmount);
        outputView.printLottos(lottos);

        List<Integer> winningNumberList = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber(winningNumberList);
        WinningNumbers winningNumbers = new WinningNumbers(winningNumberList, bonusNumber);

        LottoResult result = new LottoResult();
        result.matchLottos(lottos, winningNumbers);

        outputView.printWinningStatistics(result);
        double profitRate = result.calculateProfitRate(purchaseAmount);
        outputView.printProfitRate(profitRate);
    }
}
