package lotto;

import java.util.Map;

public class LottoMachineController {

    private final InputView inputView;
    private final LottoMachine lottoMachine;
    private final OutputView outputView;

    public LottoMachineController(InputView inputView,
                                  LottoMachine lottoMachine,
                                  OutputView outputView) {
        this.inputView = inputView;
        this.lottoMachine = lottoMachine;
        this.outputView = outputView;
    }

    public void run() {
        int amountPaid = inputView.readAmountPaid();
        Lottos lottos = lottoMachine.createLottos(amountPaid);

        outputView.printQuantity(lottos.getQuantity());
        System.out.println();
        outputView.printLottos(lottos);
        System.out.println();

        int[] winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();

        Map<LottoRank, Integer> winningResults = lottoMachine.calculateWinning(lottos, winningNumbers, bonusNumber);
        System.out.println();
        outputView.printResult(winningResults);
        System.out.println();

        double profitRate = lottoMachine.calculateProfitRate(winningResults, amountPaid);
        System.out.println();
        outputView.printProfitRate(profitRate);
    }
}
