package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoController lottoController = new LottoController();

        int purchaseAmount = getPurchaseAmount(inputView, outputView, lottoController);
        List<Lotto> purchasedLottos = lottoController.newLotto(purchaseAmount / 1000);
        outputView.printPurchasedLottos(purchasedLottos);

        Lotto winningLotto = getWinningLotto(inputView, outputView);
        int bonusNumber = getBonusNumber(inputView, outputView, winningLotto);

        printResults(lottoController, outputView, purchasedLottos, winningLotto, bonusNumber, purchaseAmount);
    }

    private static int getPurchaseAmount(InputView inputView, OutputView outputView, LottoController lottoController) {
        while (true) {
            try {
                int amount = inputView.readPurchaseAmount();
                lottoController.moneyToLottoAmount(amount); // 유효성 검사로 사용
                return amount;
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private static Lotto getWinningLotto(InputView inputView, OutputView outputView) {
        while (true) {
            try {
                return new Lotto(inputView.readWinningNumbers());
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private static int getBonusNumber(InputView inputView, OutputView outputView, Lotto winningLotto) {
        while (true) {
            try {
                int number = inputView.readBonusNumber();
                if (number < 1 || number > 45) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
                }
                if (winningLotto.getNumbers().contains(number)) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }
                return number;
            } catch (IllegalArgumentException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private static void printResults(LottoController lottoController, OutputView outputView, List<Lotto> purchasedLottos, Lotto winningLotto, int bonusNumber, int purchaseAmount) {
        List<Integer> stats = lottoController.statisticsOnWinnings(purchasedLottos, winningLotto, bonusNumber);
        double rateOfReturn = lottoController.calculateRateOfReturn(purchaseAmount, stats);
        outputView.printWinningStatistics(stats);
        outputView.printRateOfReturn(rateOfReturn);
    }
}
