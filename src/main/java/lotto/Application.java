package lotto;

import lotto.domain.model.Lottos;
import lotto.domain.result.LottoResult;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class Application {

    private static final LottoService lottoService = new LottoService();

    public static void main(String[] args) {
        try {
            Lottos lottos = purchaseLottosProcess();
            OutputView.printPurchasedLottos(lottos);

            LottoResult result = calculateResultProcess(lottos);
            OutputView.printLottoResult(result);
            OutputView.printProfitRate(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static Lottos purchaseLottosProcess() {
        while (true) {
            try {
                int purchaseAmount = InputView.inputPurchaseAmount();
                return lottoService.purchaseLottos(purchaseAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static LottoResult calculateResultProcess(Lottos lottos) {
        while (true) {
            try {
                List<Integer> winningNumbers = inputWinningNumbersProcess();
                int bonusNumber = inputBonusNumberProcess();
                return lottoService.calculateResult(lottos, winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> inputWinningNumbersProcess() {
        while (true) {
            try {
                List<Integer> winningNumbers = InputView.inputWinningNumbers();
                new lotto.domain.model.Lotto(winningNumbers);
                return winningNumbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int inputBonusNumberProcess() {
        while (true) {
            try {
                return InputView.inputBonusNumber();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
