package lotto.controller;

import java.util.List;
import lotto.domain.entity.Lotto;
import lotto.domain.entity.Statistics;
import lotto.domain.entity.WinningNumbers;
import lotto.domain.vo.PurchasePrice;
import lotto.service.JudgeService;
import lotto.service.ProfitService;
import lotto.service.PurchaseService;
import lotto.view.InputHandler;
import lotto.view.OutputHandler;

public class LottoController {

    private final InputHandler inputHandler;
    private final PurchaseService purchaseService;
    private final JudgeService judgeService;
    private final ProfitService profitService;
    private final OutputHandler outputHandler;

    public LottoController(InputHandler inputHandler,
                           PurchaseService purchaseService,
                           JudgeService judgeService,
                           ProfitService profitService,
                           OutputHandler outputHandler
    ) {
        this.inputHandler = inputHandler;
        this.purchaseService = purchaseService;
        this.judgeService = judgeService;
        this.profitService = profitService;
        this.outputHandler = outputHandler;
    }

    public void run() {
        PurchasePrice purchasePrice = inputHandler.readPurchaseAmount();
        List<Lotto> lottos =  purchaseService.purchase(purchasePrice);
        int count = purchasePrice.IssueCount();
        outputHandler.printPurchased(count, lottos);

        WinningNumbers winningNumbers = inputHandler.readWinningNumbers();

        Statistics statistics = judgeService.judge(lottos, winningNumbers);
        double profitRatio = profitService.profitRatio(statistics, purchasePrice);
        outputHandler.printStatistics(statistics, profitRatio);
    }
}
