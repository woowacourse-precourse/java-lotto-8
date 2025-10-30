package lotto.controller;

import lotto.Lotto;
import lotto.io.processor.LottoInputProcessor;
import lotto.io.processor.LottoOutputProcessor;
import lotto.service.LottoReward;
import lotto.service.LottoService;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static lotto.io.constant.InputMessage.*;
import static lotto.io.constant.OutputMessage.*;
import static lotto.io.constant.LottoUnit.LOTTO_PRICE;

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
        lottoOutputProcessor.printMessage(REQUEST_PAYMENT_AMOUNT.getMessage());
        int paymentAmount = lottoInputProcessor.processPayment();
        int purchaseAmount = paymentAmount / LOTTO_PRICE.getUnit();

        List<Lotto> lottos = lottoService.initializeLottos(purchaseAmount);

        lottoOutputProcessor.printMessage(PURCHASE_AMOUNT.format(purchaseAmount));
        lottoOutputProcessor.printLottos(lottos);

        lottoOutputProcessor.printMessage(REQUEST_LOTTO_NUMBERS.getMessage());
        Set<Integer> myLottoNumbers = lottoInputProcessor.processUserLottoNumbers();

        lottoOutputProcessor.printMessage(REQUEST_BONUS_NUMBER.getMessage());
        int bonusNumber = lottoInputProcessor.processBonusNumber();

        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);
        lottoOutputProcessor.printMessage(START_STATISTICS.format());
        for (Map.Entry<LottoReward, Integer> lottoRewardEntry : lottoRewardCount.entrySet()) {
            lottoOutputProcessor.printMessage(
                    REWARD_COUNT.format(lottoRewardEntry.getKey().getMessage(), lottoRewardEntry.getValue())
            );
        }
        int totalProfit = lottoService.calculateTotalProfit(lottoRewardCount);
        double profitRate = lottoService.calculateProfitRate(paymentAmount, totalProfit);
        lottoOutputProcessor.printMessage(PROFIT_RATE.format(profitRate));
    }

}
