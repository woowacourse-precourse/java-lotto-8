package lotto;

import lotto.controller.LottoController;
import lotto.domain.factory.LottoFactory;
import lotto.domain.winning.WinningLottoService;
import lotto.facade.LottoFacadeService;
import lotto.system.UserSystem;
import lotto.ui.InputView;
import lotto.ui.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoFactory lottoFactory = new LottoFactory();
        WinningLottoService winningLottoService = new WinningLottoService();

        LottoFacadeService lottoFacadeService = new LottoFacadeService(winningLottoService, lottoFactory);
        LottoController lottoController = new LottoController(lottoFacadeService);
        UserSystem userSystem = new UserSystem(inputView, outputView, lottoController);

        userSystem.startSystem();
    }
}
