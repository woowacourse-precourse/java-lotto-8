package lotto;

import lotto.controller.LottoController;
import lotto.controller.Parser;
import lotto.data.InMemoryLottoRepository;
import lotto.data.InMemoryWalletRepository;
import lotto.domain.WinningStatisticsCalculator;
import lotto.domain.repository.LottoRepository;
import lotto.domain.repository.WalletRepository;
import lotto.service.LottoMachine;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Parser parser = new Parser();

        LottoRepository inMemoryLottoRepository = new InMemoryLottoRepository();
        WalletRepository inMemoryWalletRepository = new InMemoryWalletRepository();

        LottoMachine lottoMachine = new LottoMachine();
        WinningStatisticsCalculator winningStatisticsCalculator = new WinningStatisticsCalculator();

        LottoService lottoService = new LottoService(
                inMemoryLottoRepository,
                inMemoryWalletRepository,
                lottoMachine,
                winningStatisticsCalculator
        );

        LottoController lottoController = new LottoController(
                inputView,
                outputView,
                parser,
                lottoService
        );

        lottoController.run();
    }
}
