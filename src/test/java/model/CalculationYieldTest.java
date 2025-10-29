package model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculationYieldTest {
    @DisplayName("수익률 계산 테스트")
    @ParameterizedTest(name = "구입금액: {0}원, 당첨금액: {1} 기대 수익률{2}%")
    @CsvSource({
            "2000,5000,150.0",
            "5000,5000,0.0",
            "5000,1000,-80.0",
    })
    void 수익률_계산_테스트(long investment,long profit,long expectedYield){
        //given
        Lottos lottos = new Lottos(investment,profit);

        //when
        double result = lottos.calculateYieldRate();

        //then
        assertThat(result).isEqualTo(expectedYield);

    }
}
