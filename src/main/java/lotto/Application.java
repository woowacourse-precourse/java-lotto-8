package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.controller.LottoController;
import lotto.domain.LottoMachine;
import lotto.domain.strategy.IssueStrategy;
import lotto.domain.strategy.RandomIssueStrategy;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        IssueStrategy issueStrategy = new RandomIssueStrategy();
        LottoMachine lottoMachine = new LottoMachine(issueStrategy);

        LottoController lottoController = new LottoController(inputView, outputView, lottoMachine);

        try {
            lottoController.run();
        } finally {
            Console.close();
        }
    }
}
