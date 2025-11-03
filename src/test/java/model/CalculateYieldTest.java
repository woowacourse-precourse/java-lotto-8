package model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculateYieldTest {
    @DisplayName("수익률 계산 테스트")
    @ParameterizedTest(name = "구입 티켓수: {0}개, 당첨금액: {1} 기대 수익률{2}%")
    @CsvSource({
            "2,5000,250.0",
            "5,5000,100.0",
            "5,1000,20.0",
            "3,13000,433.33"
    })
    void 수익률_계산_테스트(int ticketCount,long investment,double expectedYield){
        double result = CalculateYield.calculateYield(ticketCount,investment);
        assertThat(result).isEqualTo(expectedYield);
    }
}
