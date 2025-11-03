package lotto.application.port.inbound.model;

import java.math.BigDecimal;
import java.util.List;

public record Result(List<WinningStatistic> winningStatistics, BigDecimal profitRate) {
    public Result {
        winningStatistics = List.copyOf(winningStatistics);
    }
}
