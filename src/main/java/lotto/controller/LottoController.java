package lotto.controller;

import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.WinningLotto;
import lotto.service.LottoResultService;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService;
    private final LottoResultService lottoResultService;

    public LottoController(LottoService lottoService, LottoResultService lottoResultService) {
        this.lottoService = lottoService;
        this.lottoResultService = lottoResultService;
    }

    public void run() {
        // 1. 구입 금액 입력
        String amount = InputView.readPurchaseAmount();
        LottoTickets lottoTickets = lottoService.purchaseLotto(amount);
        OutputView.printLottoTickets(lottoTickets);

        // 2. 당첨 번호 입력
        String winningNumbers = InputView.readWinningNumbers();
        String bonusNumber = InputView.readBonusNumber();
        WinningLotto winningLotto = lottoService.createWinningLotto(winningNumbers, bonusNumber);

        // 3. 당첨 통계 출력
        LottoResult lottoResult = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);
        OutputView.printLottoResult(lottoResult);
    }
}
