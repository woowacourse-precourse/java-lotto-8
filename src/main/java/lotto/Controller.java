package lotto;

import java.util.List;

public class Controller {
    private final LottoMachine lottoMachine;

    public Controller() {
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        LottoMachine lottoMachine = new LottoMachine();

        List<Lotto> purchasedLottos = purchaseLottosPhase();

        WinningLotto winningLotto = createWinningLottoPhase();

        showStatisticsPhase(purchasedLottos, winningLotto);
    }

    // 로또 구매
    private List<Lotto> purchaseLottosPhase() {
        int money = InputView.inputPurchasePrice();
        List<Lotto> lottos = lottoMachine.purchaseLotto(money);
        OutputView.outputPurchaseLotto(lottos);
        return lottos;
    }

    // 당첨 번호 및 보너스 번호 입력
    private WinningLotto createWinningLottoPhase() {
        List<Integer> winningNumbers = InputView.inputLottoNumbers();
        int bonusNum = InputView.inputBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNum);
    }

    // 당첨 결과 계산 밒 결과 출력
    private void showStatisticsPhase(List<Lotto> lottos, WinningLotto winningLotto) {
        LottoStatistics statistics = new LottoStatistics(lottos, winningLotto);
        OutputView.printStatistics(statistics);
    }
}
