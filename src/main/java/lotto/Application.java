package lotto;

public class Application {
    private final Controller controller;

    private Application(Controller controller) {
        this.controller = controller;
    }

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Controller controller = new Controller(inputView, outputView);

        new Application(controller).run();
    }

    private void run() {
        readPurchaseAmountPhase();
        readWinningNumbersOnlyLottoPhase();
        readBonusNumberPhase();
        aggregateStatisticsPhase();
    }

    private void readPurchaseAmountPhase() {
        repeatUntilSuccess(controller::readPurchaseAmount);
        controller.purchaseLottos();
    }

    private void readWinningNumbersOnlyLottoPhase() {
        repeatUntilSuccess(controller::readWinningNumbersOnlyLotto);
    }

    private void readBonusNumberPhase() {
        repeatUntilSuccess(controller::readBonusNumber);
    }

    private void aggregateStatisticsPhase() {
        WinningStatistics statistics = controller.aggregateStatistics();
        controller.printStatistics(statistics);
    }

    private void repeatUntilSuccess(Runnable task) {
        while (true) {
            try {
                task.run();
                break;
            } catch (IllegalArgumentException e) {
                controller.printErrorMessage(e.getMessage());
            }
        }
    }
}
