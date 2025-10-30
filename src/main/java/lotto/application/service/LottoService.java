package lotto.application.service;

import lotto.application.port.inbound.*;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.domain.common.Money;
import lotto.domain.common.Quantity;
import lotto.domain.lotto.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class LottoService implements LottoUseCase {
    private final LottoTicketsUseCase lottoTicketsUseCase;
    private final PurchaseMoneyUseCase purchaseMoneyUseCase;
    private final WinningLottoUseCase winningLottoUseCase;

    public LottoService(LottoTicketsUseCase lottoTicketsUseCase, PurchaseMoneyUseCase purchaseMoneyUseCase, WinningLottoUseCase winningLottoUseCase) {
        this.lottoTicketsUseCase = lottoTicketsUseCase;
        this.purchaseMoneyUseCase = purchaseMoneyUseCase;
        this.winningLottoUseCase = winningLottoUseCase;
    }

    @Override
    public long calculatePurchaseAbleLottoCount(long purchaseMoneyValue) {
        purchaseMoneyUseCase.registerPurchaseMoney(purchaseMoneyValue);
        return purchaseMoneyUseCase.calculatePurchaseAbleLottoCount();
    }


    @Override
    public List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        lottoTicketsUseCase.registerLottoTickets(purchaseAbleLottoCount);
        return lottoTicketsUseCase.crateLottoRow();
    }


    @Override
    public void registerWinningLotto(List<Integer> numbers) {
        winningLottoUseCase.registerWinningLotto(numbers);
    }

    @Override
    public void registerBonusNumber(int bonusNumber) {
        winningLottoUseCase.registerBonusNumber(bonusNumber);
    }

    @Override
    public Result compute() {
        Lottos lottos = new Lottos(lottoTicketsUseCase.getLottoTickets(), winningLottoUseCase.getWinningLotto());
        Map<WinningPlace, Quantity> winningPlaceQuantityMap = lottos.winningPlaceStatistics();
        List<WinningStatistic> winningStatistics = toWinningStatistics(winningPlaceQuantityMap);
        BigDecimal profit = calculateProfit(winningPlaceQuantityMap);
        return new Result(winningStatistics, profit);
    }

    private List<WinningStatistic> toWinningStatistics(Map<WinningPlace, Quantity> map) {
        return map.entrySet().stream()
                .filter(entry -> !entry.getKey().isLastPlace())
                .map(this::toRow)
                .toList();
    }

    private WinningStatistic toRow(Map.Entry<WinningPlace, Quantity> entry) {
        WinningPlace winningPlace = entry.getKey();
        Quantity quantity = entry.getValue();
        return new WinningStatistic(winningPlace.getMessage(), quantity.value(), winningPlace.ordinal());
    }

    private BigDecimal calculateProfit(Map<WinningPlace, Quantity> winningPlaceQuantityMap) {
        Money totalAmount = winningPlaceQuantityMap.entrySet().stream()
                .map(this::calculateTotalAmount)
                .reduce(Money.zero(), Money::add);
        return purchaseMoneyUseCase.calculateProfit(totalAmount);
    }

    private Money calculateTotalAmount(Map.Entry<WinningPlace, Quantity> entry) {
        return entry.getKey().calculateTotalAmount(entry.getValue());
    }
}
