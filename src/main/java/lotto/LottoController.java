package lotto;

import java.util.List;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
    }

    // 로또 게임 실행
    public void run() {
        int purchaseAmount = getPurchaseAmount();
        List<Lotto> lottos = purchaseLottos(purchaseAmount);
        WinningNumbers winningNumbers = getWinningNumbers();
        showResult(lottos, winningNumbers, purchaseAmount);
    }

    private int getPurchaseAmount() {
        while (true) {
            try {
                return inputView.readPurchaseAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        int count = lottoMachine.calculateLottoCount(purchaseAmount);
        List<Lotto> lottos = lottoMachine.issueLottos(count);
        outputView.printLottos(lottos);
        return lottos;
    }

    private WinningNumbers getWinningNumbers() {
        while (true) {
            try {
                List<Integer> numbers = inputView.readWinningNumbers();
                int bonusNumber = inputView.readBonusNumber();
                return new WinningNumbers(numbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void showResult(List<Lotto> lottos, WinningNumbers winningNumbers, int purchaseAmount) {
        LottoResult result = calculateResult(lottos, winningNumbers);
        double profitRate = result.calculateProfitRate(purchaseAmount);
        outputView.printStatistics(result, profitRate);
    }

    private LottoResult calculateResult(List<Lotto> lottos, WinningNumbers winningNumbers) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.match(lotto);
            result.addRank(rank);
        }
        return result;
    }
}