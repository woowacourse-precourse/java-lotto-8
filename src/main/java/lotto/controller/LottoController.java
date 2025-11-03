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
        // 1. 구입 금액 입력 및 로또 구매
        LottoTickets lottoTickets = purchaseLottoWithRetry();
        OutputView.printLottoTickets(lottoTickets);

        // 2. 당첨 번호 입력
        WinningLotto winningLotto = inputWinningLottoWithRetry();

        // 3. 당첨 통계 출력
        LottoResult lottoResult = lottoResultService.calculateLottoResult(lottoTickets, winningLotto);
        OutputView.printLottoResult(lottoResult);
    }

    private LottoTickets purchaseLottoWithRetry() {
        while (true) {
            try {
                String amount = InputView.readPurchaseAmount();
                return lottoService.purchaseLotto(amount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto inputWinningLottoWithRetry() {
        while (true) {
            try {
                String winningNumbers = InputView.readWinningNumbers();
                String bonusNumber = InputView.readBonusNumber();
                return lottoService.createWinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
