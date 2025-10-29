package model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculationYieldTest {
    @DisplayName("구입금액: 2000원, 당첨금액: 5000원 일때 수익률 150%반환하는지")
    @Test
    void 이득인_경우() {
        //given
        double investment = 2000;
        double profit = 5000;
        Lottos lottos = new Lottos(investment,profit);

        //when
        double result = lottos.calculateYieldRate();

        //then
        assertThat(result).isEqualTo(150.0);
    }

    @DisplayName("구입금액: 5000원, 당첨금액: 5000원 일때 수익률 0%반환하는지")
    @Test
    void 수익이_없는_경우() {
        //given
        double investment = 5000;
        double profit = 5000;
        Lottos lottos = new Lottos(investment,profit);

        //when
        double result = lottos.calculateYieldRate();

        //then
        assertThat(result).isEqualTo(0.0);
    }

    @DisplayName("구입금액: 5000원, 당첨금액: 1000원 일때 수익률 -80%반환하는지")
    @Test
    void 손해인_경우() {
        //given
        double investment = 5000;
        double profit = 1000;
        Lottos lottos = new Lottos(investment,profit);

        //when
        double result = lottos.calculateYieldRate();

        //then
        assertThat(result).isEqualTo(-80.0);
    }
}
