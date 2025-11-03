package lotto;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

public class ProfitAnalyzerTest {

    @Test
    void 당첨개수에따라_총당첨금을_반환한다(){

        ProfitAnalyzer analyzer = new ProfitAnalyzer();
        Map<String, Integer> rankCount = Map.of("1", 1, "2", 1, "3", 1, "4", 1, "5", 1, "꽝", 1);

        assertThat(analyzer.calculateProfit(rankCount)).isEqualTo(2031555000);
    }

    @Test
    void 총당첨금과_구입금액을_이용해_수익률을_반환한다(){
        ProfitAnalyzer analyzer = new ProfitAnalyzer();
        Map<String, Integer> rankCount = Map.of("1", 1, "2", 1, "3", 1, "4", 1, "5", 1, "꽝", 1);

        assertThat(analyzer.getProfitRate(rankCount, 10000)).isEqualTo(20315550);
    }
}
