package lotto.controller;

import lotto.domain.*;
import lotto.service.LottoService;
import lotto.view.InputFacade;
import lotto.view.OutputView;

public class LottoController {
    private final InputFacade inputFacade;
    private final OutputView outputView;
    private final LottoService lottoService;

    public LottoController(InputFacade inputFacade, OutputView outputView, LottoService lottoService) {
        this.inputFacade = inputFacade;
        this.outputView = outputView;
        this.lottoService = lottoService;
    }

    public void run() {
        Money money = inputFacade.readPurchaseAmount();
        LottoTickets lottoTickets = lottoService.purchaseLottos(money);
        outputView.printPurchasedLottos(lottoTickets);

        WinningNumbers winningNumbers = inputFacade.readWinningNumbers();
        WinningStatistics statistics = new WinningStatistics(lottoTickets, winningNumbers, money);

        outputView.printStatistics(statistics);
        outputView.printProfitRate(statistics.getProfitRate());
    }
}
