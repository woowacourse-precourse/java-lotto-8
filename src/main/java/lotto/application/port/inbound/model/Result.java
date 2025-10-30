package lotto.application.port.inbound.model;

import java.math.BigDecimal;
import java.util.List;

public record Result(List<WinningStatistic> winningStatistics, BigDecimal totalAmountPercentage) {
    public Result {
        winningStatistics = List.copyOf(winningStatistics);
    }
}
