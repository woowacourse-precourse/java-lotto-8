package lotto.application.service;

import lotto.application.port.inbound.LottoUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.common.Quantity;
import lotto.domain.lotto.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class LottoService implements LottoUseCase {
    private final LottoPorts lottoPorts;
    private final LottoTicketsFactory lottoTicketsFactory;

    public LottoService(LottoPorts lottoPorts, LottoTicketsFactory lottoTicketsFactory) {
        this.lottoPorts = lottoPorts;
        this.lottoTicketsFactory = lottoTicketsFactory;
    }

    @Override
    public long calculatePurchaseAbleLottoCount(long purchaseMoneyValue) {
        // 일단은 save를 void로 하고 나중에 리턴할지 고려하자 왠만해서는 리턴할거같다
        Money money = Money.from(purchaseMoneyValue);
        PurchaseMoney purchaseMoney = new PurchaseMoney(money);
        lottoPorts.savePurchaseMoney(purchaseMoney);
        return purchaseMoney.purchaseAbleLottoTicketCount();
    }


    @Override
    public Result compute() {
        Lottos lottos = new Lottos(lottoPorts.getLottoTickets(), lottoPorts.getWinningLotto());
        Map<WinningPlace, Quantity> winningPlaceQuantityMap = lottos.winningPlaceStatistics();
        List<WinningStatistic> winningStatistics = toWinningStatistics(winningPlaceQuantityMap);
        BigDecimal profit = calculateProfit(winningPlaceQuantityMap);
        return new Result(winningStatistics, profit);
    }

    @Override
    public List<LottoRow> createLottoTickets(long purchaseAbleLottoCount) {
        LottoTickets lottoTickets = lottoTicketsFactory.create(purchaseAbleLottoCount);
        lottoPorts.saveLottoTickets(lottoTickets);
        return lottoTickets.asList().stream()
                .map(LottoTicket::value)
                .map(this::toRow)
                .toList();
    }

    @Override
    public void registerWinningLotto(List<Integer> numbers) {
        WinningLotto winningLotto = WinningLotto.of(numbers);
        lottoPorts.saveWinningLotto(winningLotto);
    }

    @Override
    public void registerBonusNumber(int bonusNumber) {
        WinningLotto winningLottoBeta = lottoPorts.getWinningLotto();
        WinningLotto with = winningLottoBeta.with(new BonusNumber(bonusNumber));
        lottoPorts.saveWinningLotto(with);

    }
    private LottoRow toRow(Lotto lotto) {
        return new LottoRow(lotto.value());
    }

    private List<WinningStatistic> toWinningStatistics(Map<WinningPlace, Quantity> map) {
        return map.entrySet().stream()
                .filter(entry -> !entry.getKey().isLast())
                .map(this::toRow)
                .toList();
    }

    private WinningStatistic toRow(Map.Entry<WinningPlace, Quantity> entry) {
        WinningPlace winningPlace = entry.getKey();
        Quantity quantity = entry.getValue();
        return new WinningStatistic(winningPlace.getMessage(), quantity.value(), winningPlace.ordinal());
    }

    private BigDecimal calculateProfit(Map<WinningPlace, Quantity> winningPlaceQuantityMap) {
        PurchaseMoney purchaseMoney = lottoPorts.getPurchaseMoney();
        Money totalAmount = winningPlaceQuantityMap.entrySet().stream()
                .map(this::calculateTotalAmount)
                .reduce(Money.zero(), Money::add);
        return purchaseMoney.calculateProfit(totalAmount).value();
    }

    private Money calculateTotalAmount(Map.Entry<WinningPlace, Quantity> entry) {
        return entry.getKey().calculateTotalAmount(entry.getValue());
    }
}
