package lotto;

import lotto.controller.LottoGameController;
import lotto.service.LottoIssuer;
import lotto.service.StatisticsCalculator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {

        // 의존성 주입
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoIssuer lottoIssuer = new LottoIssuer();
        StatisticsCalculator statisticsCalculator = new StatisticsCalculator();

        LottoGameController gameController = new LottoGameController(
                inputView,
                outputView,
                lottoIssuer,
                statisticsCalculator
        );

        // 게임 실행
        gameController.run();
    }
}
