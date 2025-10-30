package lotto.controller;

import lotto.Lotto;
import lotto.io.LottoInputProcessor;
import lotto.io.LottoOutputProcessor;
import lotto.service.LottoReward;
import lotto.service.LottoService;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class LottoController {

    private final LottoService lottoService;
    private final LottoInputProcessor lottoInputProcessor;
    private final LottoOutputProcessor lottoOutputProcessor;

    public LottoController(LottoService lottoService, LottoInputProcessor lottoInputProcessor, LottoOutputProcessor lottoOutputProcessor) {
        this.lottoService = lottoService;
        this.lottoInputProcessor = lottoInputProcessor;
        this.lottoOutputProcessor = lottoOutputProcessor;
    }

    public void execute() {
        lottoOutputProcessor.printMessage("구입금액을 입력해 주세요.");
        int paymentAmount = lottoInputProcessor.processPayment();
        int purchaseAmount = paymentAmount / 1000;

        List<Lotto> lottos = lottoService.initializeLottos(purchaseAmount);

        lottoOutputProcessor.printMessage("\n" + purchaseAmount + "개를 구매했습니다.");
        lottoOutputProcessor.printLottos(lottos);

        lottoOutputProcessor.printMessage("\n당첨 번호를 입력해 주세요.");
        Set<Integer> myLottoNumbers = lottoInputProcessor.processUserLottoNumbers();

        lottoOutputProcessor.printMessage("\n보너스 번호를 입력해 주세요.");
        int bonusNumber = lottoInputProcessor.processBonusNumber();

        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);
        System.out.println("\n당첨 통계\n---");
        for (Map.Entry<LottoReward, Integer> lottoRewardEntry : lottoRewardCount.entrySet()) {
            lottoOutputProcessor.printMessage(lottoRewardEntry.getKey().getMessage() + " - " + lottoRewardEntry.getValue() + "개");
        }
        int totalProfit = lottoService.calculateTotalProfit(lottoRewardCount);
        double profitRate = lottoService.calculateProfitRate(paymentAmount, totalProfit);
        lottoOutputProcessor.printMessage("총 수익률은 " + Math.round(profitRate * 100.0) / 100.0 + "%입니다.");
    }

}
