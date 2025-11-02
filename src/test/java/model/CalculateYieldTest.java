package model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculateYieldTest {
    @DisplayName("수익률 계산 테스트")
    @ParameterizedTest(name = "구입금액: {0}원, 당첨금액: {1} 기대 수익률{2}%")
    @CsvSource({
            "2000,5,150.0",
            "5000,5,0.0",
            "5000,1,-80.0",
            "3000,13,333.33"
    })
    void 수익률_계산_테스트(long investment,int ticketCount,double expectedYield){
        double result = CalculateYield.calculateYield(investment,ticketCount);
        assertThat(result).isEqualTo(expectedYield);
    }
}
