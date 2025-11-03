// src/test/java/lotto/WinLotteryTest.java
package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinLotteryTest {

    @Test
    @DisplayName("calculate가 예외 없이 동작하고 총상금/수익률 계산 가능")
    void calculateSmoke() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12)),
                new Lotto(List.of(1, 3, 5, 7, 9, 11))
        );
        Lotto winning = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 45;

        WinLottery wl = new WinLottery();
        wl.calculate(lottos, winning, bonus);

        int totalPrize = wl.getTotalPrize();
        double profit = wl.getProfitRate(3 * 1000);

        assertThat(totalPrize).isEqualTo(2000005000);
        double expectedPercent = (2000005000 / 3000.0) * 100;
        assertThat(profit).isCloseTo(expectedPercent, within(0.1));
    }
}
