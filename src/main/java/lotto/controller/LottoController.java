package lotto.controller;

import lotto.Lotto;
import lotto.io.processor.LottoInputProcessor;
import lotto.io.processor.LottoOutputProcessor;
import lotto.service.LottoReward;
import lotto.service.LottoService;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

import static lotto.io.constant.InputMessage.*;
import static lotto.io.constant.LottoUnit.LOTTO_PRICE;
import static lotto.io.constant.OutputMessage.*;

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
        int paymentAmount = getPaymentAmount();
        int purchaseAmount = paymentAmount / LOTTO_PRICE.getUnit();

        List<Lotto> lottos = lottoService.initializeLottos(purchaseAmount);

        lottoOutputProcessor.printMessage(PURCHASE_AMOUNT.format(purchaseAmount));
        lottoOutputProcessor.printLottos(lottos);

        Set<Integer> myLottoNumbers = getMyLottoNumbers();

        int bonusNumber = getBonusNumber(myLottoNumbers);
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        showStatistics(lottoRewardCount, paymentAmount);
    }

    private void showStatistics(Map<LottoReward, Integer> lottoRewardCount, int paymentAmount) {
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

    private int getPaymentAmount() {
        lottoOutputProcessor.printMessage(REQUEST_PAYMENT_AMOUNT.getMessage());
        return repeatUntilValid(lottoInputProcessor::processPayment);
    }

    private Set<Integer> getMyLottoNumbers() {
        lottoOutputProcessor.printMessage(REQUEST_LOTTO_NUMBERS.getMessage());
        return repeatUntilValid(lottoInputProcessor::processUserLottoNumbers);
    }

    private int getBonusNumber(Set<Integer> myLottoNumbers) {
        lottoOutputProcessor.printMessage(REQUEST_BONUS_NUMBER.getMessage());
        return repeatUntilValid(() -> lottoInputProcessor.processBonusNumber(myLottoNumbers));
    }

    private <T> T repeatUntilValid(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException e) {
                lottoOutputProcessor.printMessage(e.getMessage());
            }
        }
    }

}
