package lotto.application.service;

import lotto.application.port.inbound.CalculateProfitUseCase;
import lotto.application.port.inbound.model.LottoRow;
import lotto.application.port.inbound.model.Result;
import lotto.application.port.inbound.model.WinningLottoRow;
import lotto.application.port.inbound.model.WinningStatistic;
import lotto.domain.common.Money;
import lotto.domain.common.PurchaseMoney;
import lotto.domain.common.Quantity;
import lotto.domain.lotto.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class CalculateProfitService implements CalculateProfitUseCase {
    @Override
    public Result calculateProfitResult(long money, List<LottoRow> lottoRows, WinningLottoRow winningLottoRow) {
        LottoTickets lottoTickets = lottoTickets(lottoRows);
        WinningLotto winningLotto = winningLotto(winningLottoRow);

        Lottos lottos = new Lottos(lottoTickets, winningLotto);
        List<WinningPlaceCount> winningPlaceCounts = lottos.winningPlaceCounts();

        List<WinningStatistic> winningStatistics = toWinningStatistics(winningPlaceCounts);
        BigDecimal profit = calculateProfit(money, winningPlaceCounts);
        return new Result(winningStatistics, profit);
    }

    private LottoTickets lottoTickets(List<LottoRow> lottoRows) {
        return lottoRows.stream()
                .map(LottoRow::numbers)
                .map(Lotto::new)
                .map(LottoTicket::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), LottoTickets::new));
    }

    private WinningLotto winningLotto(WinningLottoRow winningLottoRow) {
        return WinningLotto.of(winningLottoRow.numbers(), winningLottoRow.bonusNumber());
    }

    private List<WinningStatistic> toWinningStatistics(List<WinningPlaceCount> winningPlaceCounts) {
        return winningPlaceCounts.stream()
                .filter(winningPlaceCount -> !winningPlaceCount.isLast())
                .map(this::toRow)
                .toList();
    }

    private WinningStatistic toRow(WinningPlaceCount winningPlaceCount) {
        WinningPlace winningPlace = winningPlaceCount.winningPlace();
        Quantity quantity = winningPlaceCount.quantity();
        return new WinningStatistic(winningPlace.getCode(), quantity.value(), winningPlace.ordinal());
    }

    private BigDecimal calculateProfit(long money, List<WinningPlaceCount> winningPlaceCounts) {
        PurchaseMoney purchaseMoney = new PurchaseMoney(Money.from(money));
        Money totalAmount = winningPlaceCounts.stream()
                .map(this::calculateTotalAmount)
                .reduce(Money.zero(), Money::add);
        return purchaseMoney.calculateProfit(totalAmount).value();
    }

    private Money calculateTotalAmount(WinningPlaceCount winningPlaceCount) {
        return winningPlaceCount.calculateTotalAmount();
    }
}
