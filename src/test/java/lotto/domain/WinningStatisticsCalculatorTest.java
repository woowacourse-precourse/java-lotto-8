package lotto.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningStatisticsCalculatorTest {

    @Test
    void calculate() {
        WinningStatisticsCalculator winningStatisticsCalculator = new WinningStatisticsCalculator();
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lottos lottos = new Lottos(List.of(lotto));
        WinningLotto winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
        Wallet wallet = new Wallet(new Money(3000L));

        Statistics statistics = winningStatisticsCalculator.calculate(lottos, winningLotto, wallet);

        assertThat(statistics.getProfitRate()).isEqualTo(new BigDecimal("66666666.7"));
        assertThat(statistics.getRankCounts().get(Rank.FIRST)).isEqualTo(1);
    }
}
