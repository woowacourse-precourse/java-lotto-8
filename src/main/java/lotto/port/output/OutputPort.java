package lotto.port.output;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lotto.domain.model.Lotto;
import lotto.domain.model.Rank;

public interface OutputPort {
    void printPrompt(String message);

    void printError(String message);

    void printPurchaseResult(int count, List<Lotto> tickets);

    void printStatisticsHeader();

    void printStatistics(Map<Rank, Integer> counts, BigDecimal yieldPercent);
}
