package lotto;

import lotto.controller.LottoGameController;
import lotto.service.IssueService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        IssueService issueService = new IssueService();
        LottoGameController gameController = new LottoGameController(inputView, outputView, issueService);
        gameController.run();
    }
}
