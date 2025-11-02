package lotto.controller;

import java.util.Map;
import java.util.function.Supplier;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.io.InputView;
import lotto.io.OutputFormatter;
import lotto.io.OutputView;
import lotto.service.LottoGameService;
import lotto.service.LottoGenerateService;
import lotto.service.LottoSettlementService;
import lotto.service.WinningLottoService;

public class LottoGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final OutputFormatter outputFormatter;
    private final LottoGenerateService generateService;
    private final WinningLottoService winningLottoService;
    private final LottoGameService lottoGameService;
    private final LottoSettlementService settlementService;

    public LottoGameController() {
        // 기본 구현체 직접 주입
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.outputFormatter = new OutputFormatter();
        this.generateService = new LottoGenerateService();
        this.winningLottoService = new WinningLottoService();
        this.lottoGameService = new LottoGameService();
        this.settlementService = new LottoSettlementService();

    }

    public void run() {

        int purchaseAmount = Integer.parseInt(retryUntilSuccess(inputView::readPurchaseAmount));
        LottoTickets lottoTickets =  generateService.fromRandom(purchaseAmount / 1000);
        outputView.printLines(outputFormatter.toLottoLines(lottoTickets));
        String lottoNumber = retryUntilSuccess(inputView::readWinningNumbers);
        String bonusNumber = retryUntilSuccess(inputView::readBonusNumber);
        
        Lotto lotto = generateService.fromRawNumbers(lottoNumber).getTickets().getFirst();
        
        WinningLotto winningLotto = winningLottoService.createWinningLotto(lotto, new BonusNumber(Integer.parseInt(bonusNumber)));

        Map<Rank, Integer> rankCounts = lottoGameService.countRanks(lottoTickets, winningLotto);

        long totalReward = settlementService.calculateTotalReward(rankCounts);
        double yield = settlementService.calculateYield(purchaseAmount, totalReward);

        outputView.printLines(outputFormatter.toStatisticsLines(rankCounts));
        outputView.printLine(outputFormatter.toYieldLine(yield));

    }

    private <T> T retryUntilSuccess(Supplier<T> task) {
        while (true) {
            try {
                return task.get();
            } catch (IllegalArgumentException e) {
                outputView.printLine(e.getMessage());
            }
        }
    }
}
