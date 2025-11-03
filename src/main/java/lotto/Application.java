package lotto;

import lotto.controller.LottoController;
import lotto.domain.factory.LottoFactory;
import lotto.domain.winning.WinningLottoCalculator;
import lotto.facade.LottoFacadeService;
import lotto.system.UserSystem;
import lotto.ui.InputView;
import lotto.ui.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoFactory lottoFactory = new LottoFactory();
        WinningLottoCalculator winningLottoCalculator = new WinningLottoCalculator();

        LottoFacadeService lottoFacadeService = new LottoFacadeService(winningLottoCalculator, lottoFactory);
        LottoController lottoController = new LottoController(lottoFacadeService);
        UserSystem userSystem = new UserSystem(inputView, outputView, lottoController);

        userSystem.startSystem();
    }
}
