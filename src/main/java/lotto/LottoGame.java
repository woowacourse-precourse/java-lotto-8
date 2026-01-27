package lotto;

import java.util.List;

public class LottoGame {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoGame() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    public void play() {
        int purchaseAmount = inputView.inputPurchaseAmount();
        List<Lotto> lottos = lottoMachine.purchase(purchaseAmount);
        outputView.printPurchaseResult(lottos);

        WinningNumbers winningNumbers = getWinningNumbers();

        LottoResult result = checkLottos(lottos, winningNumbers);
        outputView.printStatistics(result, purchaseAmount);
    }

    private WinningNumbers getWinningNumbers() {
        List<Integer> numbers = inputView.inputWinningNumbers();
        int bonusNumber = inputView.inputBonusNumber(numbers);
        return new WinningNumbers(numbers, bonusNumber);
    }

    private LottoResult checkLottos(List<Lotto> lottos, WinningNumbers winningNumbers) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.match(lotto);
            result.addResult(rank);
        }
        return result;
    }
}